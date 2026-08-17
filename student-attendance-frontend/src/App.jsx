import {
  Routes,
  Route,
  Navigate,
  NavLink,
  Link,
  useParams,
} from "react-router-dom";
import { useEffect, useState } from "react";
import axios from "axios";
import "./styles.css";

import {
  LayoutDashboard,
  Users,
  ClipboardCheck,
  Database,
  BarChart3,
  Settings,
  GraduationCap,
  Plus,
  Search,
  Pencil,
  Trash2,
  RefreshCw,
} from "lucide-react";


const api = axios.create({
  baseURL:
    import.meta.env.VITE_API_BASE_URL || "http://localhost:9090/api",
});

// ======================================================
// LAYOUT
// ======================================================

function Layout() {
  return (
    <div className="shell">
      <aside>
        <div className="brand">
          <GraduationCap />

          <div>
            <b>Attendify</b>
            <small>Campus ERP</small>
          </div>
        </div>

        {[
          ["/dashboard", "Dashboard", LayoutDashboard],
          ["/students", "Students", Users],
          ["/attendance", "Attendance", ClipboardCheck],
          ["/masters", "Master Data", Database],
          ["/reports", "Reports", BarChart3],
          ["/settings", "Settings", Settings],
        ].map(([p, t, I]) => (
          <NavLink
            key={p}
            className={({ isActive }) =>
              isActive ? "nav active" : "nav"
            }
            to={p}
          >
            <I size={18} />
            {t}
          </NavLink>
        ))}
      </aside>

      <main>
        <header>
          <div>
            <h1>Student Attendance</h1>
            <small>Management System</small>
          </div>

          <div className="avatar">AD</div>
        </header>

        <section className="content">
          <Routes>
            <Route
              path="/"
              element={<Navigate to="/dashboard" />}
            />

            <Route
              path="/dashboard"
              element={<Dashboard />}
            />

            <Route
              path="/students"
              element={<Students />}
            />

            <Route
              path="/students/new"
              element={<StudentForm />}
            />

            <Route
              path="/students/:id/edit"
              element={<StudentForm />}
            />

            <Route
              path="/masters"
              element={<Masters />}
            />

            <Route
              path="/attendance"
              element={
                <Simple
                  title="Attendance"
                  text="Attendance management is ready for API integration."
                />
              }
            />

            <Route
              path="/reports"
              element={
                <Simple
                  title="Reports"
                  text="Connect attendance APIs for live reports."
                />
              }
            />

            <Route
              path="/settings"
              element={
                <Simple
                  title="Settings"
                  text="Application settings."
                />
              }
            />
          </Routes>
        </section>
      </main>
    </div>
  );
}

// ======================================================
// DASHBOARD
// ======================================================

function Dashboard() {
  const [s, setS] = useState([]);

  useEffect(() => {
    api
      .get("/students")
      .then((r) =>
        setS(Array.isArray(r.data) ? r.data : [])
      )
      .catch((error) => {
        console.error("Student loading error:", error);
      });
  }, []);

  return (
    <>
      <div className="hero">
        <div>
          <span>WELCOME BACK</span>

          <h2>Good morning, Admin 👋</h2>

          <p>
            Here's what's happening with your campus today.
          </p>
        </div>

        <Link className="btn" to="/students/new">
          <Plus size={17} />
          Add Student
        </Link>
      </div>

      <div className="cards">
        {[
          ["Total Students", s.length || "—"],
          ["Present Today", "—"],
          ["Absent Today", "—"],
          ["Attendance Rate", "—"],
        ].map((x) => (
          <div className="card" key={x[0]}>
            <small>{x[0]}</small>

            <strong>{x[1]}</strong>

            <span>Live / API data</span>
          </div>
        ))}
      </div>

      <div className="grid">
        <div className="panel">
          <h3>Attendance Overview</h3>

          <p>Weekly attendance trend</p>

          <div className="bars">
            {[45, 70, 55, 82, 68, 90, 62].map(
              (h, i) => (
                <div key={i}>
                  <i style={{ height: h + "%" }}></i>

                  <small>
                    {["M", "T", "W", "T", "F", "S", "S"][i]}
                  </small>
                </div>
              )
            )}
          </div>
        </div>

        <div className="panel">
          <h3>Quick Actions</h3>

          <Link className="action" to="/students/new">
            ＋ Add Student
          </Link>

          <Link className="action" to="/attendance">
            ✓ Mark Attendance
          </Link>

          <Link className="action" to="/masters">
            ⚙ Master Data
          </Link>
        </div>
      </div>
    </>
  );
}

// ======================================================
// STUDENTS
// ======================================================

function Students() {
  const [s, setS] = useState([]);
  const [q, setQ] = useState("");

  const load = () => {
    api
      .get("/students")
      .then((r) =>
        setS(Array.isArray(r.data) ? r.data : [])
      )
      .catch((error) => {
        console.error("Student loading error:", error);
      });
  };

  useEffect(() => {
    load();
  }, []);

  const del = async (id) => {
    if (confirm("Delete this student?")) {
      try {
        await api.delete("/students/" + id);
        load();
      } catch (error) {
        console.error("Delete error:", error);
        alert("Unable to delete student.");
      }
    }
  };

  const filteredStudents = s.filter((x) =>
    (
      (x.studentCode || "") +
      " " +
      (x.firstName || "") +
      " " +
      (x.lastName || "") +
      " " +
      (x.email || "")
    )
      .toLowerCase()
      .includes(q.toLowerCase())
  );

  return (
    <>
      <div className="hero">
        <div>
          <span>STUDENT DIRECTORY</span>

          <h2>Students</h2>

          <p>Manage student records.</p>
        </div>

        <Link className="btn" to="/students/new">
          <Plus size={17} />
          Add Student
        </Link>
      </div>

      <div className="panel">
        <div className="search">
          <Search size={17} />

          <input
            placeholder="Search students..."
            value={q}
            onChange={(e) => setQ(e.target.value)}
          />
        </div>

        <table>
          <thead>
            <tr>
              <th>Student</th>
              <th>Code</th>
              <th>Department</th>
              <th>Email</th>
              <th>Phone</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>
            {filteredStudents.map((x) => (
              <tr key={x.studentId}>
                <td>
                  <b>
                    {x.firstName} {x.lastName || ""}
                  </b>
                </td>

                <td>{x.studentCode}</td>

                <td>
                  {x.department?.departmentName ||
                    x.department?.departmentCode ||
                    "—"}
                </td>

                <td>{x.email || "—"}</td>

                <td>{x.phone || "—"}</td>

                <td>
                  <Link
                    to={
                      "/students/" +
                      x.studentId +
                      "/edit"
                    }
                  >
                    <Pencil size={16} />
                  </Link>

                  <button
                    onClick={() =>
                      del(x.studentId)
                    }
                  >
                    <Trash2 size={16} />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>

        {!filteredStudents.length && (
          <div className="empty">
            No students found.
          </div>
        )}
      </div>
    </>
  );
}

// ======================================================
// STUDENT FORM
// ======================================================

function StudentForm() {
  const { id } = useParams();

  const [deps, setDeps] = useState([]);

  const [f, setF] = useState({
    studentCode: "",
    firstName: "",
    lastName: "",
    dateOfBirth: "",
    gender: "",
    email: "",
    phone: "",
    address: "",
    admissionDate: "",
    departmentId: "",
  });

  const isEdit = Boolean(id);

  // ======================================================
  // NAVIGATE TO STUDENTS
  // ======================================================

  const nav = () => {
    window.location.href = "/students";
  };

  // ======================================================
  // LOAD DEPARTMENTS
  // ======================================================

  useEffect(() => {
    api
      .get("/departments")
      .then((r) => {
        setDeps(Array.isArray(r.data) ? r.data : []);
      })
      .catch((error) => {
        console.error("Department loading error:", error);
      });
  }, []);

  // ======================================================
  // LOAD STUDENT WHEN EDITING
  // ======================================================

  useEffect(() => {
    if (!id) {
      return;
    }

    api
      .get("/students/" + id)
      .then((r) => {
        const student = r.data;

        setF({
          studentCode: student.studentCode || "",
          firstName: student.firstName || "",
          lastName: student.lastName || "",
          dateOfBirth: student.dateOfBirth || "",
          gender: student.gender || "",
          email: student.email || "",
          phone: student.phone || "",
          address: student.address || "",
          admissionDate: student.admissionDate || "",

          departmentId: student.department?.departmentId
            ? String(student.department.departmentId)
            : "",
        });
      })
      .catch((error) => {
        console.error("Student loading error:", error);
        alert("Unable to load student details.");
      });
  }, [id]);

  // ======================================================
  // HANDLE INPUT CHANGE
  // ======================================================

  const ch = (e) => {
    setF({
      ...f,
      [e.target.name]: e.target.value,
    });
  };

  // ======================================================
  // SAVE / UPDATE STUDENT
  // ======================================================

  const save = async (e) => {
    e.preventDefault();

    const p = {
      studentCode: f.studentCode,
      firstName: f.firstName,
      lastName: f.lastName,
      dateOfBirth: f.dateOfBirth || null,
      gender: f.gender,
      email: f.email,
      phone: f.phone,
      address: f.address,
      admissionDate: f.admissionDate || null,

      department: f.departmentId
        ? {
            departmentId: Number(f.departmentId),
          }
        : null,
    };

    try {
      if (isEdit) {
        // UPDATE
        await api.put("/students/" + id, p);

        alert("Student updated successfully.");
      } else {
        // CREATE
        await api.post("/students", p);

        alert("Student saved successfully.");
      }

      nav();
    } catch (error) {
      console.error(
        isEdit
          ? "Student update error:"
          : "Student save error:",
        error
      );

      console.error(
        "Backend response:",
        error.response?.data
      );

      alert(
        isEdit
          ? "Unable to update student. Check the backend console."
          : "Unable to save student. Check the backend console."
      );
    }
  };

  // ======================================================
  // FORM
  // ======================================================

  return (
    <>
      <div className="hero">
        <div>
          <span>
            {isEdit ? "EDIT STUDENT" : "STUDENT"}
          </span>

          <h2>
            {isEdit ? "Edit Student" : "Add Student"}
          </h2>

          <p>
            {isEdit
              ? "Update student information."
              : "Create a student record."}
          </p>
        </div>
      </div>

      <form
        className="panel form"
        onSubmit={save}
      >
        <div className="formgrid">

          {/* STUDENT CODE */}
          <label>
            Student Code *

            <input
              required
              type="text"
              name="studentCode"
              value={f.studentCode}
              onChange={ch}
              placeholder="Enter student code"
            />
          </label>

          {/* FIRST NAME */}
          <label>
            First Name *

            <input
              required
              type="text"
              name="firstName"
              value={f.firstName}
              onChange={ch}
              placeholder="Enter first name"
            />
          </label>

          {/* LAST NAME */}
          <label>
            Last Name

            <input
              type="text"
              name="lastName"
              value={f.lastName}
              onChange={ch}
              placeholder="Enter last name"
            />
          </label>

          {/* DATE OF BIRTH */}
          <label>
            Date of Birth

            <input
              type="date"
              name="dateOfBirth"
              value={f.dateOfBirth}
              onChange={ch}
            />
          </label>

          {/* GENDER DROPDOWN */}
          <label>
            Gender

            <select
              name="gender"
              value={f.gender}
              onChange={ch}
            >
              <option value="">
                Select gender
              </option>

              <option value="Male">
                Male
              </option>

              <option value="Female">
                Female
              </option>

              <option value="Other">
                Other
              </option>
            </select>
          </label>

          {/* EMAIL */}
          <label>
            Email

            <input
              type="email"
              name="email"
              value={f.email}
              onChange={ch}
              placeholder="Enter email"
            />
          </label>

          {/* PHONE */}
          <label>
            Phone

            <input
              type="text"
              name="phone"
              value={f.phone}
              onChange={ch}
              placeholder="Enter phone number"
            />
          </label>

          {/* ADMISSION DATE */}
          <label>
            Admission Date

            <input
              type="date"
              name="admissionDate"
              value={f.admissionDate}
              onChange={ch}
            />
          </label>

          {/* DEPARTMENT DROPDOWN */}
          <label>
            Department *

            <select
              required
              name="departmentId"
              value={f.departmentId}
              onChange={ch}
            >
              <option value="">
                Select department
              </option>

              {deps.map((d) => (
                <option
                  key={d.departmentId}
                  value={d.departmentId}
                >
                  {d.departmentName ||
                    d.departmentCode ||
                    d.name}
                </option>
              ))}
            </select>
          </label>

          {/* ADDRESS */}
          <label className="full">
            Address

            <textarea
              name="address"
              value={f.address}
              onChange={ch}
              placeholder="Enter address"
            />
          </label>
        </div>

        {/* BUTTONS */}
        <div
          style={{
            display: "flex",
            gap: "10px",
            marginTop: "20px",
          }}
        >
          <button
            type="submit"
            className="btn"
          >
            {isEdit
              ? "Update Student"
              : "Save Student"}
          </button>

          <button
            type="button"
            onClick={nav}
            style={{
              padding: "10px 16px",
              border: "1px solid #cbd5e1",
              borderRadius: "8px",
              background: "#fff",
              color: "#475569",
              cursor: "pointer",
            }}
          >
            Cancel
          </button>
        </div>
      </form>
    </>
  );
}

// ======================================================
// MASTER DATA
// ======================================================

function Masters() {
  const [departments, setDepartments] = useState([]);
  const [teachers, setTeachers] = useState([]);
  const [subjects, setSubjects] = useState([]);
  const [classes, setClasses] = useState([]);

  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  // ---------------------------------------------
  // Load ALL master data from backend
  // ---------------------------------------------

  const loadMasterData = async () => {
    try {
      setLoading(true);
      setError("");

      const [
        departmentResponse,
        teacherResponse,
        subjectResponse,
        classResponse,
      ] = await Promise.all([
        api.get("/departments"),
        api.get("/teachers"),
        api.get("/subjects"),
        api.get("/classes"),
      ]);

      setDepartments(
        Array.isArray(departmentResponse.data)
          ? departmentResponse.data
          : []
      );

      setTeachers(
        Array.isArray(teacherResponse.data)
          ? teacherResponse.data
          : []
      );

      setSubjects(
        Array.isArray(subjectResponse.data)
          ? subjectResponse.data
          : []
      );

      setClasses(
        Array.isArray(classResponse.data)
          ? classResponse.data
          : []
      );
    } catch (error) {
      console.error(
        "Master data loading error:",
        error
      );

      setError(
        "Unable to load master data. Please check your Spring Boot APIs."
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadMasterData();
  }, []);

  return (
    <>
      <div className="hero">
        <div>
          <span>CONFIGURATION</span>

          <h2>Master Data</h2>

          <p>
            Departments, teachers, subjects and classes.
          </p>
        </div>

        <button
          className="btn"
          onClick={loadMasterData}
          disabled={loading}
        >
          <RefreshCw size={16} />

          {loading ? "Loading..." : "Refresh"}
        </button>
      </div>

      {/* -----------------------------------------
          Error
      ----------------------------------------- */}

      {error && (
        <div className="panel master-error">
          <h3>Unable to load master data</h3>

          <p>{error}</p>

          <small>
            Check:
            <br />
            http://localhost:9090/api/departments
            <br />
            http://localhost:9090/api/teachers
            <br />
            http://localhost:9090/api/subjects
            <br />
            http://localhost:9090/api/classes
          </small>
        </div>
      )}

      {/* -----------------------------------------
          Loading
      ----------------------------------------- */}

      {loading ? (
        <div className="panel empty">
          <RefreshCw size={22} />

          <h3>Loading master data...</h3>

          <p>
            Getting records from PostgreSQL
            through Spring Boot.
          </p>
        </div>
      ) : (
        <>
          {/* -----------------------------------------
              Summary Cards
          ----------------------------------------- */}

          <div className="cards four">
            <div className="card">
              <small>Departments</small>

              <strong>
                {departments.length}
              </strong>

              <span>
                PostgreSQL records
              </span>
            </div>

            <div className="card">
              <small>Teachers</small>

              <strong>
                {teachers.length}
              </strong>

              <span>
                PostgreSQL records
              </span>
            </div>

            <div className="card">
              <small>Subjects</small>

              <strong>
                {subjects.length}
              </strong>

              <span>
                PostgreSQL records
              </span>
            </div>

            <div className="card">
              <small>Classes</small>

              <strong>
                {classes.length}
              </strong>

              <span>
                PostgreSQL records
              </span>
            </div>
          </div>

          {/* -----------------------------------------
              Departments
          ----------------------------------------- */}

          <div className="panel">
            <div className="master-heading">
              <div>
                <h3>Departments</h3>

                <p>
                  Departments stored in PostgreSQL
                </p>
              </div>

              <span>
                {departments.length} records
              </span>
            </div>

            {departments.length === 0 ? (
              <div className="empty">
                No department records found.
              </div>
            ) : (
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Department Code</th>
                    <th>Department Name</th>
                  </tr>
                </thead>

                <tbody>
                  {departments.map((d) => (
                    <tr
                      key={d.departmentId}
                    >
                      <td>
                        {d.departmentId}
                      </td>

                      <td>
                        <b>
                          {d.departmentCode ||
                            "—"}
                        </b>
                      </td>

                      <td>
                        {d.departmentName ||
                          d.name ||
                          "—"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>

          {/* -----------------------------------------
              Teachers
          ----------------------------------------- */}

          <div className="panel">
            <div className="master-heading">
              <div>
                <h3>Teachers</h3>

                <p>
                  Teachers stored in PostgreSQL
                </p>
              </div>

              <span>
                {teachers.length} records
              </span>
            </div>

            {teachers.length === 0 ? (
              <div className="empty">
                No teacher records found.
              </div>
            ) : (
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Department</th>
                  </tr>
                </thead>

                <tbody>
                  {teachers.map((t) => (
                    <tr
                      key={
                        t.teacherId ||
                        t.id
                      }
                    >
                      <td>
                        {t.teacherId ||
                          t.id ||
                          "—"}
                      </td>

                      <td>
                        {t.firstName
                          ? `${t.firstName} ${
                              t.lastName || ""
                            }`
                          : t.name || "—"}
                      </td>

                      <td>
                        {t.email || "—"}
                      </td>

                      <td>
                        {t.department
                          ?.departmentName ||
                          t.department?.name ||
                          "—"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>

          {/* -----------------------------------------
              Subjects
          ----------------------------------------- */}

          <div className="panel">
            <div className="master-heading">
              <div>
                <h3>Subjects</h3>

                <p>
                  Subjects stored in PostgreSQL
                </p>
              </div>

              <span>
                {subjects.length} records
              </span>
            </div>

            {subjects.length === 0 ? (
              <div className="empty">
                No subject records found.
              </div>
            ) : (
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Subject Code</th>
                    <th>Subject Name</th>
                    <th>Department</th>
                  </tr>
                </thead>

                <tbody>
                  {subjects.map((sub) => (
                    <tr
                      key={
                        sub.subjectId ||
                        sub.id
                      }
                    >
                      <td>
                        {sub.subjectId ||
                          sub.id ||
                          "—"}
                      </td>

                      <td>
                        {sub.subjectCode ||
                          sub.code ||
                          "—"}
                      </td>

                      <td>
                        {sub.subjectName ||
                          sub.name ||
                          "—"}
                      </td>

                      <td>
                        {sub.department
                          ?.departmentName ||
                          sub.department?.name ||
                          "—"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>

          {/* -----------------------------------------
              Classes / Sections
          ----------------------------------------- */}

          <div className="panel">
            <div className="master-heading">
              <div>
                <h3>Classes / Sections</h3>

                <p>
                  Classes stored in PostgreSQL
                </p>
              </div>

              <span>
                {classes.length} records
              </span>
            </div>

            {classes.length === 0 ? (
              <div className="empty">
                No class records found.
              </div>
            ) : (
              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Class</th>
                    <th>Section</th>
                    <th>Academic Year</th>
                  </tr>
                </thead>

                <tbody>
                  {classes.map((c) => (
                    <tr
                      key={
                        c.classId ||
                        c.id
                      }
                    >
                      <td>
                        {c.classId ||
                          c.id ||
                          "—"}
                      </td>

                      <td>
                        {c.className ||
                          c.name ||
                          c.class ||
                          "—"}
                      </td>

                      <td>
                        {c.section ||
                          c.sectionName ||
                          "—"}
                      </td>

                      <td>
                        {c.academicYear ||
                          "—"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            )}
          </div>
        </>
      )}
    </>
  );
}

// ======================================================
// SIMPLE PAGE
// ======================================================

function Simple({ title, text }) {
  return (
    <div className="panel empty">
      <h2>{title}</h2>

      <p>{text}</p>
    </div>
  );
}

export default Layout;