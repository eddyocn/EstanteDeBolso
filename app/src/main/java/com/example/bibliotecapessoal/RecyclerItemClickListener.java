package com.example.bibliotecapessoal;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerItemClickListener implements RecyclerView.OnItemTouchListener {
    private final OnItemClickListener listener;
    private final GestureDetector detector;

    public interface OnItemClickListener {
        void onItemClick(View view, int position);
        void onLongItemClick(View view, int position);
    }

    public RecyclerItemClickListener(Context context, RecyclerView recyclerView,
                                     OnItemClickListener listener) {
        this.listener = listener;
        detector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onSingleTapUp(@NonNull MotionEvent event) { return true; }

            @Override
            public void onLongPress(@NonNull MotionEvent event) {
                View child = recyclerView.findChildViewUnder(event.getX(), event.getY());
                if (child != null && RecyclerItemClickListener.this.listener != null) {
                    int position = recyclerView.getChildAdapterPosition(child);
                    if (position != RecyclerView.NO_POSITION) {
                        RecyclerItemClickListener.this.listener.onLongItemClick(child, position);
                    }
                }
            }
        });
    }

    @Override
    public boolean onInterceptTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent event) {
        View child = rv.findChildViewUnder(event.getX(), event.getY());
        if (child != null && listener != null && detector.onTouchEvent(event)) {
            int position = rv.getChildAdapterPosition(child);
            if (position != RecyclerView.NO_POSITION) listener.onItemClick(child, position);
            return true;
        }
        return false;
    }

    @Override public void onTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent event) { }
    @Override public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) { }
}
