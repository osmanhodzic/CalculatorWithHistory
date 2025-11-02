// dio za prikaz operacija i rezultata
// recyclerView za prikaz historije, svaka operacija ima postupak  irez

package com.example.projekat1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<History> historyList;
    private OnHistoryItemClickListener listener;

    public interface OnHistoryItemClickListener {
        void onHistoryItemClick(String clickedItem, History history);
    }

    public HistoryAdapter(List<History> historyList, OnHistoryItemClickListener listener) {
        this.historyList = historyList;
        this.listener = listener;
    }

    public void addHistoryItem(History newHistory) {
        if (historyList.size() >= 5) {
            historyList.remove(0);
        }
        historyList.add(newHistory);
        notifyDataSetChanged();
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.history_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        History history = historyList.get(position);
        holder.operationTextView.setText(history.getOperation());
        holder.resultTextView.setText(history.getResult());
        holder.operationTextView.setOnClickListener(v -> listener.onHistoryItemClick("operation", history));
        holder.resultTextView.setOnClickListener(v -> listener.onHistoryItemClick("result", history));
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView operationTextView;
        TextView resultTextView;

        public ViewHolder(View itemView) {
            super(itemView);
            operationTextView = itemView.findViewById(R.id.operationTextView);
            resultTextView = itemView.findViewById(R.id.resultTextView);
        }
    }
}
