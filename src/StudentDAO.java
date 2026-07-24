import java.sql.*;

public class StudentDAO {

    Connection conn = DBConnection.getConnection();

    public void addStudent(Student s) {

        try {

            String sql =
                    "INSERT INTO students VALUES(?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, s.getId());

            ps.setString(2, s.getName());

            ps.setString(3, s.getCourse());

            ps.setDouble(4, s.getMarks());

            ps.executeUpdate();

            System.out.println("Student Added");

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

    public void viewStudents() {

        try {

            Statement st = conn.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM students");

            while(rs.next()) {

                System.out.println(

                        rs.getInt("id")+" "

                                +rs.getString("name")+" "

                                +rs.getString("course")+" "

                                +rs.getDouble("marks")

                );

            }

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

    public void searchStudent(int id){

        try{

            String sql=
                    "SELECT * FROM students WHERE id=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                System.out.println(

                        rs.getInt("id")+" "

                                +rs.getString("name")+" "

                                +rs.getString("course")+" "

                                +rs.getDouble("marks")

                );

            }

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

    public void updateStudent(int id,double marks){

        try{

            String sql=

                    "UPDATE students SET marks=? WHERE id=?";

            PreparedStatement ps=

                    conn.prepareStatement(sql);

            ps.setDouble(1,marks);

            ps.setInt(2,id);

            ps.executeUpdate();

            System.out.println("Updated");

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

    public void deleteStudent(int id){

        try{

            String sql=
                    "DELETE FROM students WHERE id=?";

            PreparedStatement ps=
                    conn.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println("Deleted");

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

}