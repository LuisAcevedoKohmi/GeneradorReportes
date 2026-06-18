## ENDPOINT PARA MATERIAS

### POST
trae todas las materias ordenadas por id
GET http://localhost:8040/api/materias/getAllByID

### GET
crea una columna en materia
POST http://localhost:8040/api/materias/addMateria
{
  "nombre": "TEST NEW MATERIA2"
}