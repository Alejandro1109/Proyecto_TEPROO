package clase;

public class Restaurante { 
private String nProducto;
private int precio;
private int stock;
public String getnProducto() {
	return nProducto;
}
public void setnProducto(String nProducto) {
	this.nProducto = nProducto;
}
public int getPrecio() {
	return precio;
}
public void setPrecio(int precio) {
	this.precio = precio;
}
public int getStock() {
	return stock;
}
public void setStock(int stock) {
	this.stock = stock;
}
public Restaurante(String nProducto, int precio, int stock) {
	super();
	this.nProducto = nProducto;
	this.precio = precio;
	this.stock = stock;
}

}
