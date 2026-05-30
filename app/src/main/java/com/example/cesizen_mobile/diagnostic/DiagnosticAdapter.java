package com.example.cesizen_mobile.diagnostic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import fr.cesizen.mobile.R;

public class DiagnosticAdapter extends RecyclerView.Adapter<DiagnosticAdapter.QuestionViewHolder> {

    private final List<String> questions;
    private final Map<String, Boolean> answers = new HashMap<>();

    public DiagnosticAdapter(List<String> questions) {
        this.questions = questions;
        for (String q : questions) {
            answers.put(q, false);
        }
    }

    public Map<String, Boolean> getAnswers() {
        return answers;
    }

    @NonNull
    @Override
    public QuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_question, parent, false);
        return new QuestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionViewHolder holder, int position) {
        String question = questions.get(position);
        holder.text.setText(question);

        holder.switchBtn.setOnCheckedChangeListener(null);
        holder.switchBtn.setChecked(answers.get(question));

        holder.switchBtn.setOnCheckedChangeListener((buttonView, isChecked) ->
                answers.put(question, isChecked)
        );
    }

    @Override
    public int getItemCount() {
        return questions.size();
    }

    static class QuestionViewHolder extends RecyclerView.ViewHolder {
        TextView text;
        Switch switchBtn;

        public QuestionViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.question_text);
            switchBtn = itemView.findViewById(R.id.question_switch);
        }
    }
}
