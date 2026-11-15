# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 · kolumny: 46 · relacje: 5 × @ManyToOne, 4 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| actor | Actor | 5 | — |
| filming_location | FilmingLocation | 9 | — |
| movie | Movie | 6 | — |
| scene | Scene | 8 | filming_location_id, movie_id |
| scene_actor | SceneActor | 6 | actor_id, scene_id |
| traveler | Traveler | 7 | favorite_movie_id, user_account_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    actor {
        Long id PK
        LocalDate birth_date
        String first_name
        String last_name
        String nationality
    }
    filming_location {
        Long id PK
        String city
        String country
        String description
        BigDecimal latitude
        BigDecimal longitude
        String name
        Boolean public_access
        LocationType type
    }
    movie {
        Long id PK
        String director
        MovieGenre genre
        String original_title
        Integer release_year
        String title
    }
    scene {
        Long id PK
        String description
        Integer duration_seconds
        LocalDate filmed_on
        Long filming_location_id FK
        Long movie_id FK
        Integer start_second
        String title
    }
    scene_actor {
        Long id PK
        Long actor_id FK
        String character_name
        Boolean lead_role
        String note
        Long scene_id FK
    }
    traveler {
        Long id PK
        String bio
        Long favorite_movie_id FK
        String home_city
        String nickname
        Boolean public_profile
        Long user_account_id FK
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    actor ||--o{ scene_actor : "actor_id"
    filming_location ||--o{ scene : "filming_location_id"
    movie |o--o{ traveler : "favorite_movie_id"
    movie ||--o{ scene : "movie_id"
    scene ||--o{ scene_actor : "scene_id"
    user_account ||--o| traveler : "user_account_id"
```
