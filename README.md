# AutoLoc API - Activite DTO (Spring Boot)

Spring Boot 3.3.5 - Java 17 - Maven - MySQL - Lombok - Validation

## Lancer
1. Demarrer MySQL (WAMP/XAMPP) - la base `autoloc_db` est creee automatiquement.
2. Adapter `spring.datasource.username/password` dans `src/main/resources/application.properties`.
3. `mvn spring-boot:run` (ou Run dans IntelliJ/Eclipse sur `AutoLocApplication`).
4. Postman : Import -> `postman/AutoLoc-CRUD.postman_collection.json`, puis Run collection
   (ou lancer les requetes une par une dans l'ordre des dossiers).

## Architecture
```
entity/      9 entites JPA + relations du diagramme
enums/       RoleEmploye, CategorieVehicule, StatutVehicule, StatutReservation, ModePaiement
dto/         9 records DTO (validation Jakarta : @NotBlank, @NotNull, @Positive, @Email)
repository/  9 JpaRepository
service/     BaseService (CRUD generique) + 9 services (DTO <-> entite)
controller/  BaseController (GET, GET/{id}, POST, PUT/{id}, DELETE/{id}) + 9 controleurs
exception/   ResourceNotFoundException + GlobalExceptionHandler (400 / 404 / 409)
```

## Endpoints
`/api/agences` `/api/employes` `/api/equipements` `/api/vehicules` `/api/maintenances`
`/api/clients` `/api/reservations` `/api/contrats` `/api/paiements`

Les relations passent par des identifiants dans les DTO :
`agenceId`, `vehiculeId`, `clientId`, `reservationId`, `contratId`, `equipementIds` (liste).

## Captures a joindre au rapport
1. Diagramme de classes + arborescence du projet
2. Console : demarrage de l'application + tables creees (MySQL Workbench / phpMyAdmin)
3. Une entite + son DTO (code)
4. Postman : POST (201) pour chaque entite - 9 captures
5. Postman : GET liste + GET par id (200)
6. Postman : PUT (200) avec la valeur modifiee visible
7. Postman : DELETE (204) + GET apres suppression (404)
8. Postman : cascade Contrat -> Paiement (dossier "Suppression")
9. Postman : erreurs 400 (validation), 404, 409
10. Postman : Run collection - tous les tests verts
