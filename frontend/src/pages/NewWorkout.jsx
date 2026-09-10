import { useEffect, useState } from "react";
import AppLayout from "../components/AppLayout";
import api from "../api/api";
import { useNavigate } from "react-router-dom";

function NewWorkout() {
  const [activityType, setActivityType] = useState("GYM");

  const [title, setTitle] = useState("");
  const [date, setDate] = useState("");
  const [durationMinutes, setDurationMinutes] = useState("");
  const [rpe, setRpe] = useState("");
  const [notes, setNotes] = useState("");
  const navigate = useNavigate();

  // Cardio
  const [distanceKm, setDistanceKm] = useState("");
  const [averagePace, setAveragePace] = useState("");

  // Gym
  const [availableExercises, setAvailableExercises] = useState([]);
  const [selectedExerciseId, setSelectedExerciseId] = useState("");
  const [exerciseError, setExerciseError] = useState("");

  const [gymExercises, setGymExercises] = useState([]);

  useEffect(() => {
    const loadExercises = async () => {
      try {
        const response = await api.get("/api/exercises");

        const data = response.data.content ?? response.data;

        setAvailableExercises(
          Array.isArray(data) ? data : []
        );
      } catch (error) {
        console.error(error);

        setExerciseError(
          "Não foi possível carregar os exercícios."
        );
      }
    };

    loadExercises();
  }, []);

  const handleActivityChange = (type) => {
    setActivityType(type);

    if (type === "GYM") {
      setDistanceKm("");
      setAveragePace("");
    }

    if (type === "RUNNING") {
      setSelectedExerciseId("");
      setGymExercises([]);
    }
  };

  const addExercise = () => {
    if (!selectedExerciseId) {
      alert("Seleciona primeiro um exercício.");
      return;
    }

    const alreadyAdded = gymExercises.some(
      (exercise) =>
        String(exercise.exerciseId) ===
        String(selectedExerciseId)
    );

    if (alreadyAdded) {
      alert("Esse exercício já foi adicionado.");
      return;
    }

    const selectedExercise = availableExercises.find(
      (exercise) =>
        String(exercise.id) ===
        String(selectedExerciseId)
    );

    if (!selectedExercise) {
      return;
    }

    const newExercise = {
      exerciseId: Number(selectedExercise.id),
      exerciseName: selectedExercise.name,
      exerciseOrder: gymExercises.length + 1,
      sets: [
        {
          setNumber: 1,
          reps: "",
          weight: "",
        },
      ],
    };

    setGymExercises([
      ...gymExercises,
      newExercise,
    ]);

    setSelectedExerciseId("");
  };

  const removeExercise = (exerciseIndex) => {
    const updatedExercises = gymExercises
      .filter((_, index) => index !== exerciseIndex)
      .map((exercise, index) => ({
        ...exercise,
        exerciseOrder: index + 1,
      }));

    setGymExercises(updatedExercises);
  };

  const handleSetChange = (
    exerciseIndex,
    setIndex,
    field,
    value
  ) => {
    const updatedExercises = [...gymExercises];

    const updatedSets = [
      ...updatedExercises[exerciseIndex].sets,
    ];

    updatedSets[setIndex] = {
      ...updatedSets[setIndex],
      [field]: value,
    };

    updatedExercises[exerciseIndex] = {
      ...updatedExercises[exerciseIndex],
      sets: updatedSets,
    };

    setGymExercises(updatedExercises);
  };

  const addSet = (exerciseIndex) => {
    const updatedExercises = [...gymExercises];

    const currentSets =
      updatedExercises[exerciseIndex].sets;

    const newSet = {
      setNumber: currentSets.length + 1,
      reps: "",
      weight: "",
    };

    updatedExercises[exerciseIndex] = {
      ...updatedExercises[exerciseIndex],
      sets: [
        ...currentSets,
        newSet,
      ],
    };

    setGymExercises(updatedExercises);
  };

  const removeSet = (
    exerciseIndex,
    setIndex
  ) => {
    const updatedExercises = [...gymExercises];

    const currentSets =
      updatedExercises[exerciseIndex].sets;

    if (currentSets.length === 1) {
      alert(
        "Cada exercício deve ter pelo menos uma série."
      );
      return;
    }

    const updatedSets = currentSets
      .filter((_, index) => index !== setIndex)
      .map((set, index) => ({
        ...set,
        setNumber: index + 1,
      }));

    updatedExercises[exerciseIndex] = {
      ...updatedExercises[exerciseIndex],
      sets: updatedSets,
    };

    setGymExercises(updatedExercises);
  };

    const handleSubmit = async (event) => {
    event.preventDefault();

    let averageSpeed = null;

    if (activityType === "RUNNING") {
        const pace = Number(averagePace);

        if (!pace || pace <= 0) {
        alert("Introduz um ritmo médio válido.");
        return;
        }

        averageSpeed = Number(
        (60 / pace).toFixed(2)
        );
    }

    if (
        activityType === "GYM" &&
        gymExercises.length === 0
    ) {
        alert("Adiciona pelo menos um exercício.");
        return;
    }

    const exercises =
        activityType === "GYM"
        ? gymExercises.map((exercise) => ({
            exerciseId: exercise.exerciseId,
            exerciseOrder: exercise.exerciseOrder,

            sets: exercise.sets.map((set) => ({
                setNumber: set.setNumber,
                reps: Number(set.reps),
                weight: Number(set.weight),
            })),
            }))
        : null;

    const workout = {
        title,
        activityType,
        date,
        durationMinutes: Number(durationMinutes),

        rpe:
        rpe
            ? Number(rpe)
            : null,

        notes:
        notes || null,

        cardio:
        activityType === "RUNNING"
            ? {
                distanceKm: Number(distanceKm),
                averagePace: Number(averagePace),
                averageSpeed,
            }
            : null,

        exercises,
    };

    console.log("A enviar:", workout);

    try {
        const response = await api.post(
        "/api/workouts",
        workout
        );

        console.log(
        "Treino criado:",
        response.data
        );

        navigate("/workouts");
    } catch (error) {
        console.error(
        "Erro ao criar treino:",
        error.response?.data || error
        );

        alert(
        error.response?.data?.message ||
            "Não foi possível guardar o treino."
        );
    }
    };

  return (
    <AppLayout>
      <div className="new-workout-header">
        <div>
          <p className="fittrack-label accent-text">
            NOVO TREINO
          </p>

          <h1 className="fittrack-title">
            Registar atividade
          </h1>

          <p>
            Adiciona um novo treino ao teu histórico.
          </p>
        </div>
      </div>

      <form
        className="glass-card workout-form"
        onSubmit={handleSubmit}
      >
        {/* TIPO DE ATIVIDADE */}
        <div className="form-group">
          <label className="fittrack-label">
            TIPO DE ATIVIDADE
          </label>

          <div className="activity-selector">
            <button
              type="button"
              className={`activity-button ${
                activityType === "GYM"
                  ? "active"
                  : ""
              }`}
              onClick={() =>
                handleActivityChange(
                  "GYM"
                )
              }
            >
              Gym
            </button>

            <button
              type="button"
              className={`activity-button ${
                activityType === "RUNNING"
                  ? "active"
                  : ""
              }`}
              onClick={() =>
                handleActivityChange(
                  "RUNNING"
                )
              }
            >
              Running
            </button>
          </div>
        </div>

        {/* TÍTULO */}
        <div className="form-group">
          <label className="fittrack-label">
            TÍTULO
          </label>

          <input
            type="text"
            value={title}
            onChange={(event) =>
              setTitle(
                event.target.value
              )
            }
            placeholder={
              activityType === "GYM"
                ? "Ex: Upper Body"
                : "Ex: Corrida Tempo"
            }
            maxLength={120}
            required
          />
        </div>

        {/* CAMPOS GERAIS */}
        <div className="form-row">
          <div className="form-group">
            <label className="fittrack-label">
              DATA E HORA
            </label>

            <input
              type="datetime-local"
              value={date}
              onChange={(event) =>
                setDate(
                  event.target.value
                )
              }
              required
            />
          </div>

          <div className="form-group">
            <label className="fittrack-label">
              DURAÇÃO
            </label>

            <input
              type="number"
              value={
                durationMinutes
              }
              onChange={(event) =>
                setDurationMinutes(
                  event.target.value
                )
              }
              placeholder="Minutos"
              min="1"
              required
            />
          </div>

          <div className="form-group">
            <label className="fittrack-label">
              RPE
            </label>

            <input
              type="number"
              value={rpe}
              onChange={(event) =>
                setRpe(
                  event.target.value
                )
              }
              placeholder="1-10"
              min="1"
              max="10"
            />
          </div>
        </div>

        {/* RUNNING */}
        {activityType ===
          "RUNNING" && (
          <>
            <div className="section-header">
              <div>
                <p className="fittrack-label accent-text">
                  CARDIO
                </p>

                <h2 className="fittrack-title">
                  Dados da corrida
                </h2>
              </div>
            </div>

            <div className="form-row">
              <div className="form-group">
                <label className="fittrack-label">
                  DISTÂNCIA
                </label>

                <input
                  type="number"
                  step="0.01"
                  min="0.01"
                  value={
                    distanceKm
                  }
                  onChange={(
                    event
                  ) =>
                    setDistanceKm(
                      event.target
                        .value
                    )
                  }
                  placeholder="Ex: 10"
                  required
                />
              </div>

              <div className="form-group">
                <label className="fittrack-label">
                  RITMO MÉDIO
                </label>

                <input
                  type="number"
                  step="0.01"
                  min="0.01"
                  value={
                    averagePace
                  }
                  onChange={(
                    event
                  ) =>
                    setAveragePace(
                      event.target
                        .value
                    )
                  }
                  placeholder="Ex: 5.30"
                  required
                />
              </div>
            </div>
          </>
        )}

        {/* GYM */}
        {activityType ===
          "GYM" && (
          <>
            <div className="section-header">
              <div>
                <p className="fittrack-label accent-text">
                  MUSCULAÇÃO
                </p>

                <h2 className="fittrack-title">
                  Exercícios
                </h2>
              </div>
            </div>

            {exerciseError && (
              <p className="workouts-message">
                {exerciseError}
              </p>
            )}

            <div className="form-group">
              <label className="fittrack-label">
                ADICIONAR EXERCÍCIO
              </label>

              <div
                style={{
                  display: "flex",
                  gap: "10px",
                }}
              >
                <select
                  value={
                    selectedExerciseId
                  }
                  onChange={(
                    event
                  ) =>
                    setSelectedExerciseId(
                      event.target
                        .value
                    )
                  }
                >
                  <option value="">
                    Seleciona um exercício
                  </option>

                  {availableExercises.map(
                    (exercise) => (
                      <option
                        key={
                          exercise.id
                        }
                        value={
                          exercise.id
                        }
                      >
                        {
                          exercise.name
                        }
                      </option>
                    )
                  )}
                </select>

                <button
                  type="button"
                  className="primary-button"
                  onClick={
                    addExercise
                  }
                >
                  + Adicionar
                </button>
              </div>
            </div>

            {gymExercises.map(
              (
                exercise,
                exerciseIndex
              ) => (
                <div
                  className="glass-card gym-exercise-card"
                  key={
                    exercise.exerciseId
                  }
                >
                  <div className="gym-exercise-header">
                    <div>
                      <p className="fittrack-label accent-text">
                        EXERCÍCIO{" "}
                        {
                          exercise.exerciseOrder
                        }
                      </p>

                      <h3 className="fittrack-title">
                        {
                          exercise.exerciseName
                        }
                      </h3>
                    </div>

                    <button
                      type="button"
                      className="activity-button"
                      onClick={() =>
                        removeExercise(
                          exerciseIndex
                        )
                      }
                    >
                      Remover exercício
                    </button>
                  </div>

                  <div className="gym-sets">
                    {exercise.sets.map(
                      (
                        set,
                        setIndex
                      ) => (
                        <div
                          className="gym-set-row"
                          key={
                            set.setNumber
                          }
                        >
                          <div className="set-number">
                            Série{" "}
                            {
                              set.setNumber
                            }
                          </div>

                          <div className="form-group">
                            <label className="fittrack-label">
                              REPS
                            </label>

                            <input
                              type="number"
                              min="1"
                              value={
                                set.reps
                              }
                              onChange={(
                                event
                              ) =>
                                handleSetChange(
                                  exerciseIndex,
                                  setIndex,
                                  "reps",
                                  event
                                    .target
                                    .value
                                )
                              }
                              placeholder="10"
                              required
                            />
                          </div>

                          <div className="form-group">
                            <label className="fittrack-label">
                              PESO
                            </label>

                            <input
                              type="number"
                              min="0"
                              step="0.5"
                              value={
                                set.weight
                              }
                              onChange={(
                                event
                              ) =>
                                handleSetChange(
                                  exerciseIndex,
                                  setIndex,
                                  "weight",
                                  event
                                    .target
                                    .value
                                )
                              }
                              placeholder="60 kg"
                              required
                            />
                          </div>

                          <button
                            type="button"
                            className="activity-button"
                            onClick={() =>
                              removeSet(
                                exerciseIndex,
                                setIndex
                              )
                            }
                          >
                            Remover
                          </button>
                        </div>
                      )
                    )}
                  </div>

                  <button
                    type="button"
                    className="activity-button"
                    onClick={() =>
                      addSet(
                        exerciseIndex
                      )
                    }
                  >
                    + Adicionar série
                  </button>
                </div>
              )
            )}
          </>
        )}

        {/* NOTAS */}
        <div className="form-group">
          <label className="fittrack-label">
            NOTAS
          </label>

          <textarea
            value={notes}
            onChange={(event) =>
              setNotes(
                event.target.value
              )
            }
            placeholder="Como correu o treino?"
            maxLength={2000}
            rows={5}
          />
        </div>

        {/* GUARDAR */}
        <div className="workout-form-actions">
          <button
            type="submit"
            className="primary-button"
          >
            Guardar treino
          </button>
        </div>
      </form>
    </AppLayout>
  );
}

export default NewWorkout;