package model;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
public class Dot implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(nullable = false)
    private Double x;

    @Column(nullable = false)
    private Double y;

    @Column(nullable = false)
    private Integer r = 1;

    @Column(nullable = false)
    private boolean result;

    @Column(nullable = false)
    private String currentTime;

    public Dot() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Double getX() { return x; }
    public void setX(Double x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }

    public Integer getR() { return r; }
    public void setR(Integer r) { this.r = r; }

    public boolean isResult() { return result; }
    public void setResult(boolean result) { this.result = result; }

    public String getCurrentTime() { return currentTime; }
    public void setCurrentTime(String currentTime) { this.currentTime = currentTime; }

    public String getStringResult() {
        return result ? "Попал!" : "Мимо!";
    }
}
