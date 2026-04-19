package ge.ibsu.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "regions")
public class Region {

    @Id
    @Column(name = "region_id")
    private Long regionId;

    @Column(name = "region_name")
    private String regionName;

    public Long getId() {
        return regionId;
    }

    public void setId(Long regionId) {
        this.regionId = regionId;
    }

    public String getName() {
        return regionName;
    }

    public void setName(String regionName) {
        this.regionName = regionName;
    }
}