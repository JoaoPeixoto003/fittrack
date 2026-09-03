import { useEffect, useState } from "react";
import AppLayout from "../components/AppLayout";
import api from "../api/api";

function Dashboard() {
  const [dashboard, setDashboard] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadDashboard = async () => {
      try {
        const response = await api.get("/api/dashboard");
        setDashboard(response.data);
      } catch (error) {
        setError("Não foi possível carregar o dashboard.");
      } finally {
        setLoading(false);
      }
    };

    loadDashboard();
  }, []);

  if (loading) {
    return (
      <AppLayout>
        <p>A carregar dashboard...</p>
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
      <div className="dashboard-header">
        <div>
          <p className="fittrack-label accent-text">PERFORMANCE</p>
          <h1 className="fittrack-title">Olá, atleta 👋</h1>
          <p>O teu resumo de treino está pronto.</p>
        </div>
      </div>

      <section className="dashboard-grid">
        <div className="glass-card metric-card">
          <p className="fittrack-label">TOTAL DE TREINOS</p>
          <strong>{dashboard.totalWorkouts}</strong>
          <span>workouts registados</span>
        </div>

        <div className="glass-card metric-card">
          <p className="fittrack-label">HORAS DE TREINO</p>
          <strong>{dashboard.totalTrainingHours}</strong>
          <span>horas acumuladas</span>
        </div>

        <div className="glass-card metric-card">
          <p className="fittrack-label">TREINOS ESTA SEMANA</p>
          <strong>{dashboard.workoutsThisWeek}</strong>
          <span>esta semana</span>
        </div>

        <div className="glass-card metric-card">
          <p className="fittrack-label">PESO ATUAL</p>
          <strong>
            {dashboard.currentWeight != null
              ? `${dashboard.currentWeight} kg`
              : "--"}
          </strong>
          <span>último registo</span>
        </div>
      </section>

      <section className="dashboard-section">
        <div className="section-header">
          <div>
            <p className="fittrack-label accent-text">
              ATIVIDADE RECENTE
            </p>

            <h2 className="fittrack-title">
              Últimos treinos
            </h2>
          </div>
        </div>

        <div className="glass-card recent-workouts">
          {dashboard.latestWorkouts?.length > 0 ? (
            dashboard.latestWorkouts.map((workout) => (
              <div className="workout-row" key={workout.id}>
                <div>
                  <h3>{workout.title}</h3>

                  <p>
                    {workout.activityType} ·{" "}
                    {new Date(workout.date).toLocaleDateString(
                      "pt-PT"
                    )}
                  </p>
                </div>

                <div className="workout-duration">
                  <strong>
                    {workout.durationMinutes}
                  </strong>

                  <span>min</span>
                </div>
              </div>
            ))
          ) : (
            <p className="empty-state">
              Ainda não existem treinos registados.
            </p>
          )}
        </div>
      </section>
      <section className="dashboard-section">
      <div className="section-header">
        <div>
          <p className="fittrack-label accent-text">
            PROGRESSO
          </p>

          <h2 className="fittrack-title">
            Evolução de peso
          </h2>
        </div>
      </div>

      <div className="glass-card weight-progress-card">
        <div className="weight-progress-item">
          <span className="fittrack-label">
            PESO ANTERIOR
          </span>

          <strong>
            {dashboard.progress?.previousWeight != null
              ? `${dashboard.progress.previousWeight} kg`
              : "--"}
          </strong>
        </div>

        <div className="weight-progress-arrow">
          →
        </div>

        <div className="weight-progress-item">
          <span className="fittrack-label">
            PESO ATUAL
          </span>

          <strong className="accent-text">
            {dashboard.progress?.currentWeight != null
              ? `${dashboard.progress.currentWeight} kg`
              : "--"}
          </strong>
        </div>

        <div className="weight-progress-result">
          <span className="fittrack-label">
            DIFERENÇA
          </span>

          <strong
            className={
              dashboard.progress?.difference < 0
                ? "weight-down"
                : dashboard.progress?.difference > 0
                ? "weight-up"
                : ""
            }
          >
            {dashboard.progress?.difference != null
              ? `${dashboard.progress.difference > 0 ? "+" : ""}${dashboard.progress.difference} kg`
              : "--"}
          </strong>
        </div>
      </div>
    </section>
    </AppLayout>
  );
}

export default Dashboard;