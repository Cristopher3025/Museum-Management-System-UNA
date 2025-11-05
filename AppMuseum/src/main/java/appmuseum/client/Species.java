
package appmuseum.client;

import java.util.Date;

public class Species {
    private Long specieid;
    private String namescientificspecie;
    private String namecommonspecie;
    private Date dateextinctionspecie;
    private String eraspecie;
    private Long speciewight;
    private Long speciesize;
    private String speciecharacteristic;
    private CollectionM collectionid;

    public Species(String namescientificspecie, String namecommonspecie, String eraspecie, Long speciewight, Long speciesize, String speciecharacteristic) {
        this.namescientificspecie = namescientificspecie;
        this.namecommonspecie = namecommonspecie;
        this.eraspecie = eraspecie;
        this.speciewight = speciewight;
        this.speciesize = speciesize;
        this.speciecharacteristic = speciecharacteristic;
    }

    public Long getSpecieid() {
        return specieid;
    }

    public void setSpecieid(Long specieid) {
        this.specieid = specieid;
    }

    public String getNamescientificspecie() {
        return namescientificspecie;
    }

    public void setNamescientificspecie(String namescientificspecie) {
        this.namescientificspecie = namescientificspecie;
    }

    public String getNamecommonspecie() {
        return namecommonspecie;
    }

    public void setNamecommonspecie(String namecommonspecie) {
        this.namecommonspecie = namecommonspecie;
    }

    public Date getDateextinctionspecie() {
        return dateextinctionspecie;
    }

    public void setDateextinctionspecie(Date dateextinctionspecie) {
        this.dateextinctionspecie = dateextinctionspecie;
    }

    public String getEraspecie() {
        return eraspecie;
    }

    public void setEraspecie(String eraspecie) {
        this.eraspecie = eraspecie;
    }

    public Long getSpeciewight() {
        return speciewight;
    }

    public void setSpeciewight(Long speciewight) {
        this.speciewight = speciewight;
    }

    public Long getSpeciesize() {
        return speciesize;
    }

    public void setSpeciesize(Long speciesize) {
        this.speciesize = speciesize;
    }

    public String getSpeciecharacteristic() {
        return speciecharacteristic;
    }

    public void setSpeciecharacteristic(String speciecharacteristic) {
        this.speciecharacteristic = speciecharacteristic;
    }

    public CollectionM getCollectionid() {
        return collectionid;
    }

    public void setCollectionid(CollectionM collectionid) {
        this.collectionid = collectionid;
    }

}
