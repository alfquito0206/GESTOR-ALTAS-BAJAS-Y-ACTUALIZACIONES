package Modelo;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.table.DefaultTableModel;
 public class BaseSql extends Conexion{
 public boolean registrarBase(Usuarios usr){
        PreparedStatement ps= null;
        Connection con= getConexion();
        String sql="INSERT INTO usuarios(contrasena,usuario) VALUES(?,?)";
        try {
            ps=con.prepareStatement(sql);
            ps.setString(1, usr.getContraseña());
            ps.setString(2, usr.getUsuario());
            ps.execute();
        return true;
        } catch (SQLException ex) {
            Logger.getLogger(BaseSql.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    } 
 public boolean registrartareas(Tarea tra){
        PreparedStatement ps= null;
        Connection con= getConexion();
        String sql="INSERT INTO tareas(id,nombre,descripcion,fecha,responsable) VALUES(?,?,?,?,?)";
        try {
            ps=con.prepareStatement(sql);
            ps.setInt(1, tra.getId());
            ps.setString(2, tra.getNombre());
            ps.setString(3, tra.getDescripcion());
            ps.setString(4, tra.getFecha());
            ps.setString(5, tra.getResponsable());
            ps.execute();
        return true;
        } catch (SQLException ex) {
            Logger.getLogger(BaseSql.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
 public int Yaexiste(String usuario){
        PreparedStatement ps= null;
        ResultSet rs=null;
        Connection con= getConexion();
        String sql="SELECT count(usuario) FROM usuarios WHERE usuario= ?";
        try {
            ps=con.prepareStatement(sql);
            ps.setString(1, usuario);
            rs= ps.executeQuery();          
            if(rs.next()){
                return rs.getInt(1);
            }
            return 1;         
        } catch (SQLException ex) {
            Logger.getLogger(BaseSql.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 1;      
    }  
 public boolean login(Usuarios usr){
        PreparedStatement ps= null;
        ResultSet rs=null;
        Connection con= getConexion();
        String sql="SELECT contrasena,usuario,id FROM usuarios WHERE usuario= ?";
        try {
            ps=con.prepareStatement(sql);
            ps.setString(1, usr.getUsuario());
            rs= ps.executeQuery();          
            if(rs.next()){
                if(usr.getContraseña().equals(rs.getString(1))){
            usr.setUsuario(rs.getString(2));             
            usr.setId(rs.getInt(3));
             return true;
                }              
                else{
                     return false;         
                }
            }
            return false;         
        } catch (SQLException ex) {
            Logger.getLogger(BaseSql.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;      
    }   
 public int validarId(String idp){
        PreparedStatement ps= null;
        ResultSet rs=null;
        Connection con= getConexion();
        String sql="SELECT count(id) FROM tareas WHERE id= ?";
        try {
            ps=con.prepareStatement(sql);
            ps.setString(1, idp);
            rs= ps.executeQuery();          
            if(rs.next()){
                return rs.getInt(1);
            }
            return 1;         
        } catch (SQLException ex) {
            Logger.getLogger(BaseSql.class.getName()).log(Level.SEVERE, null, ex);
        }
        return 1;      
    }
 public int IDeliminar(String idEliminar) {
    Connection con = null;
    PreparedStatement ps = null;
    try {
        con = getConexion();
        String sql = "DELETE FROM tareas WHERE id = ?";   
        ps = con.prepareStatement(sql);
        ps.setString(1, idEliminar);      
        int filasAfectadas = ps.executeUpdate();
        return filasAfectadas; 
    } catch (SQLException ex) {
        ex.printStackTrace(); 
        return 0;
    } finally {
        try {
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            ex.printStackTrace(); 
        }
    }
}
 public void mostrarTabla(DefaultTableModel tblTareas){
     try{
  tblTareas.setRowCount(0);
        tblTareas.setColumnCount(0);
        Connection con = getConexion();
        String sql = "SELECT id, nombre, descripcion, fecha, responsable FROM tareas";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        tblTareas.addColumn("id");
        tblTareas.addColumn("nombre");
        tblTareas.addColumn("descripcion");
        tblTareas.addColumn("fecha");
        tblTareas.addColumn("responsable");
  while (rs.next()) {///////////////////SE REPETIRA MIENTRAS rs.next== true LO QUE QUIERE DECIR QUE EXISTE UNA FILA SI YA NO HAY rs.next==false
 
        }
    }
    catch(SQLException ex){   
    }       
 }
 public boolean validarCorreo(String correo) {
        Pattern pattern = Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$");
        Matcher matcher = pattern.matcher(correo);
        return matcher.find();
    }
} 