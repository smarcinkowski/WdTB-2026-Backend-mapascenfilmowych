package pl.wsb.mapascenfilmowych.traveler.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import pl.wsb.mapascenfilmowych.account.domain.UserAccount;
import pl.wsb.mapascenfilmowych.movie.entity.Movie;

@Entity
@Table(name = "traveler")
public class Traveler {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false, unique = true)
    private UserAccount account;

    @Column(name = "nickname", nullable = false, length = 40)
    private String nickname;

    @Column(name = "home_city", length = 60)
    private String homeCity;

    @Column(name = "bio", length = 300)
    private String bio;

    @Column(name = "public_profile", nullable = false)
    private Boolean publicProfile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "favorite_movie_id")
    private Movie favoriteMovie;

    protected Traveler() {}

    public Traveler(
        UserAccount account,
        String nickname,
        String homeCity,
        String bio,
        Boolean publicProfile,
        Movie favoriteMovie
    ) {
        this.account = account;
        this.nickname = nickname;
        this.homeCity = homeCity;
        this.bio = bio;
        this.publicProfile = publicProfile;
        this.favoriteMovie = favoriteMovie;
    }

    public Long getId() {
        return id;
    }

    public UserAccount getAccount() {
        return account;
    }

    public String getNickname() {
        return nickname;
    }

    public String getHomeCity() {
        return homeCity;
    }

    public String getBio() {
        return bio;
    }

    public Boolean getPublicProfile() {
        return publicProfile;
    }

    public Movie getFavoriteMovie() {
        return favoriteMovie;
    }
}
