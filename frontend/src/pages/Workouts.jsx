import { useEffect, useState } from "react";
import AppLayout from "../components/AppLayout";
import api from "../api/api";
import { useNavigate } from "react-router-dom";

function Workouts() {
  const [workouts, setWorkouts] = useState([]);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const loadWorkouts = async () => {
      setLoading(true);
      setError("");

      try {
        const response = await api.get(
          `/api/workouts?page=${page}&size=6`
        );

        setWorkouts(response.data.content);
        setTotalPages(response.data.totalPages);
      } catch (error) {
        setError("Não foi possível carregar os treinos.");
      } finally {
        setLoading(false);
      }
    };

    loadWorkouts();
  }, [page]);

  return (
            <AppLayout>
            <div className="workouts-header">
                <div>
                <p className="fittrack-label accent-text">
                    HISTÓRICO
                </p>

                <h1 className="fittrack-title">
                    Os teus treinos
                </h1>

                <p>
                    Consulta o histórico das tuas atividades.
                </p>
                </div>

                <button
                className="primary-button"
                onClick={() => navigate("/workouts/new")}
                >
                + Novo treino
                </button>

            </div>

            {loading && (
                <p className="workouts-message">
                A carregar treinos...
                </p>
            )}

            {error && (
                <p className="workouts-message">
                {error}
                </p>
            )}

            {!loading && !error && workouts.length === 0 && (
                <div className="glass-card workouts-empty">
                <h2>Ainda não tens treinos.</h2>
                <p>
                    Regista o teu primeiro treino para começares.
                </p>
                </div>
            )}

            {!loading && !error && workouts.length > 0 && (
                <>
                <section className="workouts-grid">
        {workouts.map((workout) => (
            <article
            className="glass-card workout-card"
            key={workout.id}
            onClick={() =>
                navigate(`/workouts/${workout.id}`)
            }
            >
            <div className="workout-card-top">
                <span className="workout-type">
                {workout.activityType}
                </span>

                <span className="workout-rpe">
                RPE {workout.rpe ?? "--"}
                </span>
            </div>

            <h2 className="fittrack-title">
                {workout.title}
            </h2>

            <p className="workout-date">
                {new Date(workout.date).toLocaleDateString(
                "pt-PT",
                {
                    day: "2-digit",
                    month: "short",
                    year: "numeric",
                }
                )}
            </p>

            <div className="workout-card-metrics">
                <div>
                <span>DURAÇÃO</span>
                <strong>
                    {workout.durationMinutes} min
                </strong>
                </div>

                {workout.cardio?.distanceKm != null && (
                <div>
                    <span>DISTÂNCIA</span>
                    <strong>
                    {workout.cardio.distanceKm} km
                    </strong>
                </div>
                )}

                {workout.exercises?.length > 0 && (
                <div>
                    <span>EXERCÍCIOS</span>
                    <strong>
                    {workout.exercises.length}
                    </strong>
                </div>
                )}
            </div>
            </article>
        ))}
        </section>
          {totalPages > 1 && (
            <div className="pagination">
              <button
                disabled={page === 0}
                onClick={() => setPage(page - 1)}
              >
                Anterior
              </button>

              <span>
                Página {page + 1} de {totalPages}
              </span>

              <button
                disabled={page + 1 >= totalPages}
                onClick={() => setPage(page + 1)}
              >
                Seguinte
              </button>
            </div>
          )}
        </>
      )}
    </AppLayout>
  );
}

export default Workouts;