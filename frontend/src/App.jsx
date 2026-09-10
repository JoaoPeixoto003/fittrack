import { Routes, Route, Navigate } from "react-router-dom";

import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import ProtectedRoute from "./routes/ProtectedRoute";
import Workouts from "./pages/Workouts";
import NewWorkout from "./pages/NewWorkout";
import WorkoutDetails from "./pages/WorkoutDetails";
import Exercises from "./pages/Exercises";
import NewExercise from "./pages/NewExercise";
import TrainingPlans from "./pages/TrainingPlans";
import NewTrainingPlan from "./pages/NewTrainingPlan";
import TrainingPlanDetails from "./pages/TrainingPlanDetails";

function App() {
  return (
    <Routes>
      <Route path="/" element={<Navigate to="/dashboard" replace />} />

      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />

      <Route
        path="/dashboard"
        element={
          <ProtectedRoute>
            <Dashboard />
          </ProtectedRoute>
        }
      />

      <Route
        path="/workouts"
        element={
          <ProtectedRoute>
            <Workouts />
          </ProtectedRoute>
        }
      />

      <Route
        path="/workouts/new"
        element={
          <ProtectedRoute>
            <NewWorkout />
          </ProtectedRoute>
        }
      />

      <Route
        path="/workouts/:id"
        element={
          <ProtectedRoute>
            <WorkoutDetails />
          </ProtectedRoute>
        }
      />

      <Route
        path="/exercises"
        element={
          <ProtectedRoute>
            <Exercises />
          </ProtectedRoute>
        }
      />

      <Route
        path="/exercises/new"
        element={
          <ProtectedRoute>
            <NewExercise />
          </ProtectedRoute>
        }
      />

      <Route
        path="/training-plans"
        element={
          <ProtectedRoute>
            <TrainingPlans />
          </ProtectedRoute>
        }
      />
      <Route
        path="/training-plans/new"
        element={
          <ProtectedRoute>
            <NewTrainingPlan />
          </ProtectedRoute>
        }
      />

      <Route
        path="/training-plans/:id"
        element={
          <ProtectedRoute>
            <TrainingPlanDetails />
          </ProtectedRoute>
        }
      />

    </Routes>


  );
}

export default App;