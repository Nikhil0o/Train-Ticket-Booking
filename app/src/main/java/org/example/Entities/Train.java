package org.example.Entities;
import java.util.*;

public class Train {
    private String trainId;

    private String trainNo;

    private List<List<Integer>> seats;

    private Map<String , String> stationTime;

    private List <String> station;

    public Train (String trainId,String trainNo, List<List<Integer>> seats,Map<String,String> stationTime,List<String> station){
        this.trainId=trainId;

        this.trainNo=trainNo;

        this.seats=seats;

       this.stationTime=stationTime;

       this.station=station;
    }

    public String getTrainId(){
        return trainId;
    }

    public String getTrainNo(){
        return trainNo;
    }

    public void setTrainNo(String trainNo){
        this.trainNo=trainNo;
    }

    public List<List<Integer>> getSeats(){
        return seats;
    }
    public void setSeats(List<List<Integer>> seats){
        this.seats=seats;
    }
    public Map<String , String> getStationTime(){
        return stationTime;
    }
    public void setStationTime(Map<String , String> stationTime){
        this.stationTime=stationTime;
    }
    public List <String> getStation(){
        return station;
    }
    public void setStation(List <String> station){
        this.station=station;
    }

    public String getTraininfo(){
        return String.format("Train ID : %s Train No. :%s",trainId,trainNo);
    }

}
