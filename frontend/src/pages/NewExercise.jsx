import { useState } from "react";
import { useNavigate } from "react-router-dom";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function NewExercise() {
  const navigate = useNavigate();

  const [name, setName] = useState("");
  const [muscleGroup, setMuscleGroup] = useState("");
  const [equipment, setEquipment] = useState("");
  const [description, setDescription] = useState("");

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const muscleGroups = [
    "CHEST",
    "BACK",
    "SHOULDERS",
    "BICEPS",
    "TRICEPS",
    "QUADRICEPS",
    "HAMSTRINGS",
    "GLUTES",
    "CALVES",
    "CORE",
    "FULL_BODY",
  ];

  const equipments = [
    "BARBELL",
    "DUMBBELL",
    "MACHINE",
    "CABLE",
    "BODYWEIGHT",
    "KETTLEBELL",
    "OTHER",
  ];

  const handleSubmit = async (event) => {
    event.preventDefault();

    setLoading(true);
    setError("");

    const exercise = {
      name,
      muscleGroup,
      equipment,
      description: description || null,
    };

    try {
      await api.post("/api/exercises", exercise);

      navigate("/exercises");
    } catch (error) {
      console.error(
        "Erro ao criar exercício:",
        error.response?.data || error
      );

      setError(
        error.response?.data?.message ||
          "Não foi possível criar o exercício."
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
            NOVO EXERCÍCIO
          </p>

          <h1 className="fittrack-title">
            Criar exercício
          </h1>

          <p>
            Adiciona um novo exercício à tua biblioteca.
          </p>
        </div>

        <button
          type="button"
          className="activity-button"
          onClick={() => navigate("/exercises")}
        >
          ← Voltar
        </button>
      </div>

      <form
        className="glass-card exercise-form"
        onSubmit={handleSubmit}
      >
        <div className="exercise-form-group">
          <label htmlFor="exercise-name">
            Nome
          </label>

          <input
            id="exercise-name"
            type="text"
            value={name}
            onChange={(event) =>
              setName(event.target.value)
            }
            placeholder="Ex: Squat"
            maxLength={120}
            required
          />
        </div>

        <div className="exercise-form-group">
          <label htmlFor="muscle-group">
            Grupo muscular
          </label>

          <select
            id="muscle-group"
            value={muscleGroup}
            onChange={(event) =>
              setMuscleGroup(event.target.value)
            }
            required
          >
            <option value="">
              Seleciona um grupo muscular
            </option>

            {muscleGroups.map((group) => (
              <option key={group} value={group}>
                {group.replace("_", " ")}
              </option>
            ))}
          </select>
        </div>

        <div className="exercise-form-group">
          <label htmlFor="equipment">
            Equipamento
          </label>

          <select
            id="equipment"
            value={equipment}
            onChange={(event) =>
              setEquipment(event.target.value)
            }
            required
          >
            <option value="">
              Seleciona o equipamento
            </option>

            {equipments.map((item) => (
              <option key={item} value={item}>
                {item}
              </option>
            ))}
          </select>
        </div>

        <div className="exercise-form-group">
          <label htmlFor="description">
            Descrição
          </label>

          <textarea
            id="description"
            value={description}
            onChange={(event) =>
              setDescription(event.target.value)
            }
            placeholder="Descrição opcional do exercício..."
            maxLength={1000}
            rows={5}
          />
        </div>

        {error && (
          <p className="exercise-form-error">
            {error}
          </p>
        )}

        <div className="exercise-form-actions">
          <button
            type="button"
            className="activity-button"
            onClick={() => navigate("/exercises")}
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
              : "Guardar exercício"}
          </button>
        </div>
      </form>
    </AppLayout>
  );
}

export default NewExercise;