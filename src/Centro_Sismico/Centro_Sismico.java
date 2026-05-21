package Centro_Sismico;
import java.util.ArrayList;
import java.util.List;

public class Centro_Sismico {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        // Arreglo de prueba con positivos consecutivos (inicio) y negativos consecutivos (fin)
		        int[] lecturas = {5, 8, 0, -3, 4, 0, -2, -5, 12, 14, 0, -1, 5, -3, 2, -8, -9};

		        List<List<Integer>> regionesValidas = new ArrayList<>();
		        List<Integer> indicesInicios = new ArrayList<>();
		        
		        int i = 0;
		        int totalLecturas = lecturas.length;

		        // 1. Identificación y Delimitación de Regiones
		        while (i < totalLecturas - 1) {
		            // Condición de Inicio: Dos números positivos consecutivos
		            if (lecturas[i] > 0 && lecturas[i+1] > 0) {
		                int inicioRegion = i;
		                List<Integer> regionActual = new ArrayList<>();
		                regionActual.add(lecturas[i]);
		                regionActual.add(lecturas[i+1]);
		                
		                int j = i + 2;
		                boolean finEncontrado = false;
		                
		                while (j < totalLecturas && !finEncontrado) {
		                    regionActual.add(lecturas[j]);
		                    // Condición de Fin: Dos números negativos consecutivos
		                    if (lecturas[j] < 0 && lecturas[j-1] < 0) {
		                        finEncontrado = true;
		                    }
		                    j++;
		                }
		                
		                if (finEncontrado) {
		                    regionesValidas.add(regionActual);
		                    indicesInicios.add(inicioRegion);
		                    i = j; // Secuencialidad: No se anidan ni se solapan
		                } else {
		                    i++;
		                }
		            } else {
		                i++;
		            }
		        }

		        // 2. Análisis Interno de Requerimientos
		        int totalRegiones = regionesValidas.size();
		        int posicionMayorPromedio = -1;
		        double mayorPromedioMatematico = -Double.MAX_VALUE;
		        int regionesInestables = 0;
		        int maxRachaAlternaGlobal = 0;
		        int regionConRachaAlternaMasLarga = -1;
		        
		        int totalCerosAtrapados = 0;
		        int longitudTotalRegiones = 0;

		        for (int k = 0; k < totalRegiones; k++) {
		            List<Integer> region = regionesValidas.get(k);
		            longitudTotalRegiones += region.size();
		            
		            List<Integer> datosUtiles = new ArrayList<>();
		            int cerosEnRegion = 0;
		            
		            for (int val : region) {
		                if (val == 0) {
		                    cerosEnRegion++;
		                } else {
		                    datosUtiles.add(val);
		                }
		            }
		            totalCerosAtrapados += cerosEnRegion;

		            // Calcular Promedio de Datos Útiles
		            double sumaUtiles = 0;
		            for (int val : datosUtiles) sumaUtiles += val;
		            double promedioUtiles = datosUtiles.isEmpty() ? 0 : sumaUtiles / datosUtiles.size();

		            if (promedioUtiles > mayorPromedioMatematico) {
		                mayorPromedioMatematico = promedioUtiles;
		                posicionMayorPromedio = indicesInicios.get(k);
		            }

		            // Evaluar Estabilidad (Sucesión de 3 o más valores en decrecimiento estricto)
		            boolean esInestable = false;
		            int contadorDecreciente = 1;
		            for (int m = 1; m < datosUtiles.size(); m++) {
		                if (datosUtiles.get(m) < datosUtiles.get(m - 1)) {
		                    contadorDecreciente++;
		                    if (contadorDecreciente >= 3) {
		                        esInestable = true;
		                    }
		                } else {
		                    contadorDecreciente = 1;
		                }
		            }
		            if (esInestable) regionesInestables++;

		            // Evaluar Tendencia Alterna Más Larga
		            int rachaAlternaActual = 1;
		            int maxRachaAlternaRegion = datosUtiles.isEmpty() ? 0 : 1;
		            
		            for (int m = 1; m < datosUtiles.size(); m++) {
		                int s1 = Integer.signum(datosUtiles.get(m));
		                int s2 = Integer.signum(datosUtiles.get(m - 1));
		                if (s1 != s2 && s1 != 0 && s2 != 0) {
		                    rachaAlternaActual++;
		                    if (rachaAlternaActual > maxRachaAlternaRegion) {
		                        maxRachaAlternaRegion = rachaAlternaActual;
		                    }
		                } else {
		                    rachaAlternaActual = 1;
		                }
		            }

		            if (maxRachaAlternaRegion > maxRachaAlternaGlobal) {
		                maxRachaAlternaGlobal = maxRachaAlternaRegion;
		                regionConRachaAlternaMasLarga = k + 1;
		            }
		        }

		        double porcentajeCerosAtrapados = longitudTotalRegiones == 0 ? 0 : ((double) totalCerosAtrapados / longitudTotalRegiones) * 100;

		        // 3. Exponer Resultados Obligatorios
		        System.out.println("--- EJERCICIO 5: CENTRO DE ANÁLISIS SÍSMICO ---");
		        System.out.println("1. Cantidad total de regiones válidas encontradas: " + totalRegiones);
		        System.out.println("2. Posición física inicial (índice) de la región con mayor promedio: " + posicionMayorPromedio);
		        System.out.println("3. Cuántas regiones fueron clasificadas como 'inestables': " + regionesInestables);
		        System.out.println("4. Región con la sucesión de Tendencia Alterna más larga: Región " + regionConRachaAlternaMasLarga);
		        System.out.printf("5. Porcentaje total de 'ecos' (ceros) atrapados: %.2f%%\n", porcentajeCerosAtrapados);
		    }
		}
	


