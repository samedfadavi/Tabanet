package com.tba.pmnezarat;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;

/**
 * Created by This on 12/21/2015.
 */
public class TbaTextView extends TextView {


    public TbaTextView(Context context) {
        super(context);
        Typeface face= StaticUtilities.TypeFace1(context);
        this.setTypeface(face);
    }

    public TbaTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Typeface face= StaticUtilities.TypeFace1(context);
        this.setTypeface(face);
    }

    public TbaTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        Typeface face= StaticUtilities.TypeFace1(context);
        this.setTypeface(face);
    }

    protected void onDraw (Canvas canvas) {
        super.onDraw(canvas);


    }

}
