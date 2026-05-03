#include <iostream>
#include <fstream>
#include <string>
using namespace std;

int main() {
    ifstream archivo("/Users/macbook/proyectos/Ejercicio2/productos.txt");
    string nombre, nombreMayor;
    double precio, total = 0, maxSub = 0;
    int cantidad;

    if (!archivo.is_open()) {
        cout << "Error: no se pudo abrir el archivo." << endl;
        return 1;
    }

    while (archivo >> nombre >> precio >> cantidad) {
        double subtotal = precio * cantidad;
        cout << "Producto: " << nombre << endl;
        cout << "Subtotal: $" << subtotal << endl;
        cout << "----------------------------" << endl;

        total += subtotal;
        if (subtotal > maxSub) {
            maxSub = subtotal;
            nombreMayor = nombre;
        }
    }

    archivo.close();
    cout << "Total general: $" << total << endl;
    cout << "Producto mayor ingreso: " << nombreMayor << " ($" << maxSub << ")" << endl;
    return 0;
}
