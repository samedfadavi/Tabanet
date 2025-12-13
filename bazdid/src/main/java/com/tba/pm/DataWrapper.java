package com.tba.pm;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by This on 02/07/2016.
 */
public class DataWrapper implements Serializable {

    private List<TajhizeBazdid> parliaments;

    public DataWrapper(List<TajhizeBazdid> data) {
        this.parliaments = data;
    }

    public List<TajhizeBazdid> tajhizeBazdidList() {
        return this.parliaments;
    }

}
