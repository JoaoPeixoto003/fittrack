import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function NewTrainingPlan() {
  const navigate = useNavigate();

  const [name, setName] = useState("");
  const [description, setDescription] = useState("");

  const [availableExercises, setAvailableExercises] = useState([]);
  const [selectedExerciseId, setSelectedExerciseId] = useState("");
  const [planExercises, setPlanExercises] = useState([]);

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadExercises = async () => {
      try {
        const response = await api.get("/api/exercises");

        const data =
          response.data.content ?? response.data;

        setAvailableExercises(
          Array.isArray(data) ? data : []
        );
      } catch (error) {
        console.error(error);
        setError("Não foi possível carregar os exercícios.");
      }
    };

    loadExercises();
  }, []);

  const addExercise = () => {
    if (!selectedExerciseId) {
      return;
    }

    const exercise = availableExercises.find(
      (item) => item.id === Number(selectedExerciseId)
    );

    if (!exercise) {
      return;
    }

    const alreadyAdded = planExercises.some(
      (item) => item.exerciseId === exercise.id
    );

    if (alreadyAdded) {
      return;
    }

    setPlanExercises([
      ...planExercises,
      {
        exerciseId: exercise.id,
        exerciseName: exercise.name,
        exerciseOrder: planExercises.length + 1,
        targetSets: 3,
        minReps: 8,
        maxReps: 12,
      },
    ]);

    setSelectedExerciseId("");
  };

  const updateExercise = (index, field, value) => {
    const updated = [...planExercises];

    updated[index] = {
      ...updated[index],
      [field]: value,
    };

    setPlanExercises(updated);
  };

  const removeExercise = (index) => {
    const updated = planExercises
      .filter((_, exerciseIndex) => exerciseIndex !== index)
      .map((exercise, exerciseIndex) => ({
        ...exercise,
        exerciseOrder: exerciseIndex + 1,
      }));

    setPlanExercises(updated);
  };

  const handleSubmit = async (event) => {
    event.preventDefault();

    if (planExercises.length === 0) {
      setError("Adiciona pelo menos um exercício ao plano.");
      return;
    }

    setLoading(true);
    setError("");

    const trainingPlan = {
      name,
      description: description || null,

      exercises: planExercises.map((exercise) => ({
        exerciseId: exercise.exerciseId,
        exerciseOrder: exercise.exerciseOrder,
        targetSets: Number(exercise.targetSets),
        minReps: Number(exercise.minReps),
        maxReps: Number(exercise.maxReps),
      })),
    };

    try {
      await api.post("/api/plans", trainingPlan);

      navigate("/training-plans");
    } catch (error) {
      console.error(
        "Erro ao criar plano:",
        error.response?.data || error
      );

      setError(
        error.response?.data?.message ||
          "Não foi possível criar o plano."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <AppLayout>
      <div className="workout-details-header">
        <div>
          <p className="fittrack-label accent-text">
            NOVO PLANO
          </p>

          <h1 className="fittrack-title">
            Criar plano de treino
          </h1>

          <p>
            Define os exercícios, séries e intervalo de repetições.
          </p>
        </div>

        <button
          type="button"
          className="activity-button"
          onClick={() => navigate("/training-plans")}
        >
          ← Voltar
        </button>
      </div>

      <form
        className="training-plan-form"
        onSubmit={handleSubmit}
      >
        <section className="glass-card plan-form-section">
          <div className="exercise-form-group">
            <label htmlFor="plan-name">
              Nome do plano
            </label>

            <input
              id="plan-name"
              type="text"
              value={name}
              onChange={(event) =>
                setName(event.target.value)
              }
              placeholder="Ex: Push Day"
              maxLength={120}
              required
            />
          </div>

          <div className="exercise-form-group">
            <label htmlFor="plan-description">
              Descrição
            </label>

            <textarea
              id="plan-description"
              value={description}
              onChange={(event) =>
                setDescription(event.target.value)
              }
              placeholder="Ex: Peito, ombros e tríceps."
              maxLength={1000}
              rows={4}
            />
          </div>
        </section>

        <section className="glass-card plan-form-section">
          <div className="plan-section-header">
            <div>
              <p className="fittrack-label accent-text">
                EXERCÍCIOS
              </p>

              <h2 className="fittrack-title">
                Exercícios do plano
              </h2>
            </div>
          </div>

          <div className="plan-add-exercise">
            <select
              value={selectedExerciseId}
              onChange={(event) =>
                setSelectedExerciseId(event.target.value)
              }
            >
              <option value="">
                Seleciona um exercício
              </option>

              {availableExercises.map((exercise) => (
                <option
                  key={exercise.id}
                  value={exercise.id}
                >
                  {exercise.name}
                </option>
              ))}
            </select>

            <button
              type="button"
              className="primary-button"
              onClick={addExercise}
            >
              + Adicionar
            </button>
          </div>

          <div className="plan-exercises-list">
            {planExercises.map((exercise, index) => (
              <div
                key={exercise.exerciseId}
                className="plan-exercise-item"
              >
                <div className="plan-exercise-header">
                  <div>
                    <span className="fittrack-label">
                      EXERCÍCIO {index + 1}
                    </span>

                    <h3 className="fittrack-title">
                      {exercise.exerciseName}
                    </h3>
                  </div>

                  <button
                    type="button"
                    className="remove-button"
                    onClick={() => removeExercise(index)}
                  >
                    Remover
                  </button>
                </div>

                <div className="plan-exercise-fields">
                  <div className="exercise-form-group">
                    <label>Séries</label>

                    <input
                      type="number"
                      min="1"
                      value={exercise.targetSets}
                      onChange={(event) =>
                        updateExercise(
                          index,
                          "targetSets",
                          event.target.value
                        )
                      }
                      required
                    />
                  </div>

                  <div className="exercise-form-group">
                    <label>Reps mínimas</label>

                    <input
                      type="number"
                      min="1"
                      value={exercise.minReps}
                      onChange={(event) =>
                        updateExercise(
                          index,
                          "minReps",
                          event.target.value
                        )
                      }
                      required
                    />
                  </div>

                  <div className="exercise-form-group">
                    <label>Reps máximas</label>

                    <input
                      type="number"
                      min="1"
                      value={exercise.maxReps}
                      onChange={(event) =>
                        updateExercise(
                          index,
                          "maxReps",
                          event.target.value
                        )
                      }
                      required
                    />
                  </div>
                </div>
              </div>
            ))}
          </div>
        </section>

        {error && (
          <p className="exercise-form-error">
            {error}
          </p>
        )}

        <div className="exercise-form-actions">
          <button
            type="button"
            className="activity-button"
            onClick={() => navigate("/training-plans")}
          >
            Cancelar
          </button>

          <button
            type="submit"
            className="primary-button"
            disabled={loading}
          >
            {loading
              ? "A guardar..."
              : "Guardar plano"}
          </button>
        </div>
      </form>
    </AppLayout>
  );
}

export default NewTrainingPlan;