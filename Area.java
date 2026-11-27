package Juego;

public class Area 
{
    private int cx;
    private int cy;
    private int ancho;
    private int alto;
   
    public Area() 
    {
        this.cx = 0;
        this.cy = 0;
        this.ancho = 1;
        this.alto = 1;
    }
    
    public Area(int cx, int cy, int ancho, int alto) 
    {
        this.cx = cx;
        this.cy = cy;
        setAncho(ancho);
        setAlto(alto);
    }
    
 public boolean hayColision(Area e) 
    {
     
        int thisLeft = this.cx - this.ancho/2;
        int thisRight = this.cx + this.ancho/2;
        int thisTop = this.cy + this.alto/2;
        int thisBottom = this.cy - this.alto/2;
  
        int otraLeft = e.cx - e.ancho/2;
        int otraRight = e.cx + e.ancho/2;
        int otraTop = e.cy + e.alto/2;
        int otraBottom = e.cy - e.alto/2;
 
        if (thisRight <= otraLeft || thisLeft >= otraRight || thisTop <= otraBottom || thisBottom >= otraTop) 
        {   
            return false;
        }
        return true;
    }
    public int getCx() 
    {
        return cx;
    }
    
    public void setCx(int cx) {
        this.cx = cx;
    }
    
    public int getCy() {
        return cy;
    }
    
    public void setCy(int cy) {
        this.cy = cy;
    }
    
    public int getAncho() {
        return ancho;
    }
    
    public void setAncho(int ancho) {
        if (ancho <= 0) {
            throw new IllegalArgumentException("El ancho debe ser mayor que cero");
        }
        this.ancho = ancho;
    }
    
    public int getAlto() {
        return alto;
    }
    
    public void setAlto(int alto) {
        if (alto <= 0) {
            throw new IllegalArgumentException("El alto debe ser mayor que cero");
        }
        this.alto = alto;
    }
    
    // Método para mostrar información del área (opcional)
    public void muestra() {
        System.out.println("Area: (" + cx + "," + cy + "), ancho=" + ancho + ", alto=" + alto);
    }
}