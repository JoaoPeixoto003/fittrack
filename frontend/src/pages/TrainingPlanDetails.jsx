import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function TrainingPlanDetails() {
  const { id } = useParams();
  const navigate = useNavigate();

  const [plan, setPlan] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadPlan = async () => {
      try {
        const response = await api.get(`/api/plans/${id}`);
        setPlan(response.data);
      } catch (error) {
        console.error(error);

        setError(
          error.response?.data?.message ||
            "Não foi possível carregar o plano."
        );
      } finally {
        setLoading(false);
      }
    };

    loadPlan();
  }, [id]);

  if (loading) {
    return (
      <AppLayout>
        <p>A carregar plano...</p>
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
            DETALHES DO PLANO
          </p>

          <h1 className="fittrack-title">
            {plan.name}
          </h1>

          {plan.description && (
            <p>{plan.description}</p>
          )}
        </div>

        <button
          type="button"
          className="activity-button"
          onClick={() => navigate("/training-plans")}
        >
          ← Voltar
        </button>
      </div>

      <section className="workout-details-section">
        <div className="section-header">
          <div>
            <p className="fittrack-label accent-text">
              EXERCÍCIOS
            </p>

            <h2 className="fittrack-title">
              Exercícios do plano
            </h2>
          </div>
        </div>

        {plan.exercises?.length > 0 ? (
          <div className="plan-details-list">
            {plan.exercises
              .sort(
                (a, b) =>
                  a.exerciseOrder - b.exerciseOrder
              )
              .map((exercise) => (
                <div
                  key={exercise.exerciseId}
                  className="glass-card plan-detail-card"
                >
                  <div>
                    <span className="fittrack-label">
                      EXERCÍCIO {exercise.exerciseOrder}
                    </span>

                    <h3 className="fittrack-title">
                      {exercise.exerciseName}
                    </h3>
                  </div>

                  <div className="plan-detail-metrics">
                    <div>
                      <span>SÉRIES</span>
                      <strong>
                        {exercise.targetSets}
                      </strong>
                    </div>

                    <div>
                      <span>REPETIÇÕES</span>
                      <strong>
                        {exercise.minReps} -{" "}
                        {exercise.maxReps}
                      </strong>
                    </div>
                  </div>
                </div>
              ))}
          </div>
        ) : (
          <div className="glass-card workouts-empty">
            <p>
              Este plano não tem exercícios.
            </p>
          </div>
        )}
      </section>
    </AppLayout>
  );
}

export default TrainingPlanDetails;