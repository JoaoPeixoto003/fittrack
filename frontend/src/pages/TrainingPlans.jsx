import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function TrainingPlans() {
  const navigate = useNavigate();

  const [plans, setPlans] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadPlans = async () => {
      try {
        const response = await api.get("/api/plans");

        const data =
          response.data.content ?? response.data;

        setPlans(
          Array.isArray(data) ? data : []
        );
      } catch (error) {
        console.error(error);

        setError(
          "Não foi possível carregar os planos."
        );
      } finally {
        setLoading(false);
      }
    };

    loadPlans();
  }, []);

  return (
    <AppLayout>
      <div className="workouts-header">
        <div>
          <p className="fittrack-label accent-text">
            PLANOS
          </p>

          <h1 className="fittrack-title">
            Planos de treino
          </h1>

          <p>
            Organiza os teus exercícios em planos reutilizáveis.
          </p>
        </div>

        <button
          className="primary-button"
          onClick={() => navigate("/training-plans/new")}
        >
          + Novo plano
        </button>
      </div>

      {loading && (
        <p className="workouts-message">
          A carregar planos...
        </p>
      )}

      {error && (
        <p className="workouts-message">
          {error}
        </p>
      )}

      {!loading &&
        !error &&
        plans.length === 0 && (
          <div className="glass-card workouts-empty">
            <h2>
              Ainda não tens planos.
            </h2>

            <p>
              Cria o teu primeiro plano de treino.
            </p>
          </div>
        )}

      {!loading &&
        !error &&
        plans.length > 0 && (
          <section className="training-plans-grid">
            {plans.map((plan) => (
                <article
                key={plan.id}
                className="glass-card training-plan-card"
                onClick={() => navigate(`/training-plans/${plan.id}`)}
                >
                <div>
                  <p className="fittrack-label accent-text">
                    PLANO
                  </p>

                  <h2 className="fittrack-title">
                    {plan.name}
                  </h2>

                  {plan.description && (
                    <p className="training-plan-description">
                      {plan.description}
                    </p>
                  )}
                </div>

                <div className="training-plan-footer">
                  <span>
                    {plan.exercises?.length ?? 0} exercícios
                  </span>
                </div>
              </article>
            ))}
          </section>
        )}
    </AppLayout>
  );
}

export default TrainingPlans;