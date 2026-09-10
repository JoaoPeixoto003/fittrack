import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function Exercises() {
  const navigate = useNavigate();

  const [exercises, setExercises] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadExercises = async () => {
      try {
        const response = await api.get("/api/exercises");

        const data =
          response.data.content ?? response.data;

        setExercises(
          Array.isArray(data) ? data : []
        );
      } catch (error) {
        console.error(error);

        setError(
          "Não foi possível carregar os exercícios."
        );
      } finally {
        setLoading(false);
      }
    };

    loadExercises();
  }, []);

  return (
    <AppLayout>
      <div className="workouts-header">
        <div>
          <p className="fittrack-label accent-text">
            BIBLIOTECA
          </p>

          <h1 className="fittrack-title">
            Exercícios
          </h1>

          <p>
            Consulta os exercícios disponíveis para
            os teus treinos.
          </p>
        </div>

        <button
          className="primary-button"
          onClick={() => navigate("/exercises/new")}
        >
          + Novo exercício
        </button>
      </div>

      {loading && (
        <p className="workouts-message">
          A carregar exercícios...
        </p>
      )}

      {error && (
        <p className="workouts-message">
          {error}
        </p>
      )}

      {!loading &&
        !error &&
        exercises.length === 0 && (
          <div className="glass-card workouts-empty">
            <h2>
              Ainda não existem exercícios.
            </h2>

            <p>
              Adiciona exercícios para começares a
              criar os teus treinos.
            </p>
          </div>
        )}

      {!loading &&
        !error &&
        exercises.length > 0 && (
          <section className="exercises-grid">
            {exercises.map((exercise) => (
              <article
                className="glass-card exercise-card"
                key={exercise.id}
              >
                <p className="fittrack-label accent-text">
                  EXERCÍCIO
                </p>

                <h2 className="fittrack-title">
                  {exercise.name}
                </h2>

                {exercise.muscleGroup && (
                  <span className="exercise-muscle">
                    {exercise.muscleGroup}
                  </span>
                )}
              </article>
            ))}
          </section>
        )}
    </AppLayout>
  );
}

export default Exercises;