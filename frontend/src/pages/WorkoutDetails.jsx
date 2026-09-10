import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function WorkoutDetails() {
  const { id } = useParams();
  const navigate = useNavigate();

  const [workout, setWorkout] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadWorkout = async () => {
      try {
        const response = await api.get(`/api/workouts/${id}`);

        setWorkout(response.data);
      } catch (error) {
        console.error(error);

        setError(
          error.response?.data?.message ||
            "Não foi possível carregar o treino."
        );
      } finally {
        setLoading(false);
      }
    };

    loadWorkout();
  }, [id]);

  if (loading) {
    return (
      <AppLayout>
        <p>A carregar treino...</p>
      </AppLayout>
    );
  }

  if (error) {
    return (
      <AppLayout>
        <p>{error}</p>
      </AppLayout>
    );
  }

  return (
    <AppLayout>
      <div className="workout-details-header">
        <div>
          <p className="fittrack-label accent-text">
            DETALHES DO TREINO
          </p>

          <h1 className="fittrack-title">
            {workout.title}
          </h1>

          <p>
            {workout.activityType} ·{" "}
            {new Date(workout.date).toLocaleString(
              "pt-PT"
            )}
          </p>
        </div>

        <button
          type="button"
          className="activity-button"
          onClick={() => navigate("/workouts")}
        >
          ← Voltar
        </button>
      </div>

      <section className="details-grid">
        <div className="glass-card detail-card">
          <span className="fittrack-label">
            DURAÇÃO
          </span>

          <strong>
            {workout.durationMinutes} min
          </strong>
        </div>

        <div className="glass-card detail-card">
          <span className="fittrack-label">
            RPE
          </span>

          <strong>
            {workout.rpe ?? "--"}
          </strong>
        </div>

        <div className="glass-card detail-card">
          <span className="fittrack-label">
            TIPO
          </span>

          <strong>
            {workout.activityType}
          </strong>
        </div>
      </section>

      {workout.activityType === "RUNNING" &&
        workout.cardio && (
          <section className="workout-details-section">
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

            <div className="details-grid">
              <div className="glass-card detail-card">
                <span className="fittrack-label">
                  DISTÂNCIA
                </span>

                <strong>
                  {workout.cardio.distanceKm} km
                </strong>
              </div>

              <div className="glass-card detail-card">
                <span className="fittrack-label">
                  RITMO MÉDIO
                </span>

                <strong>
                  {workout.cardio.averagePace ??
                    "--"}
                </strong>
              </div>

              <div className="glass-card detail-card">
                <span className="fittrack-label">
                  VELOCIDADE MÉDIA
                </span>

                <strong>
                  {workout.cardio.averageSpeed != null
                    ? `${workout.cardio.averageSpeed} km/h`
                    : "--"}
                </strong>
              </div>
            </div>
          </section>
        )}

      {workout.activityType === "GYM" &&
        workout.exercises?.length > 0 && (
          <section className="workout-details-section">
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

            <div className="details-exercises">
              {workout.exercises.map((exercise) => (
                <div
                  className="glass-card detail-exercise-card"
                  key={exercise.exerciseId}
                >
                  <h3 className="fittrack-title">
                    {exercise.exerciseName}
                  </h3>

                  <div className="detail-sets">
                    {exercise.sets.map((set) => (
                      <div
                        className="detail-set-row"
                        key={set.setNumber}
                      >
                        <span>
                          Série {set.setNumber}
                        </span>

                        <strong>
                          {set.reps} reps
                        </strong>

                        <strong>
                          {set.weight} kg
                        </strong>
                      </div>
                    ))}
                  </div>
                </div>
              ))}
            </div>
          </section>
        )}

      {workout.notes && (
        <section className="workout-details-section">
          <div className="section-header">
            <div>
              <p className="fittrack-label accent-text">
                NOTAS
              </p>

              <h2 className="fittrack-title">
                Notas do treino
              </h2>
            </div>
          </div>

          <div className="glass-card workout-notes">
            {workout.notes}
          </div>
        </section>
      )}
    </AppLayout>
  );
}

export default WorkoutDetails;