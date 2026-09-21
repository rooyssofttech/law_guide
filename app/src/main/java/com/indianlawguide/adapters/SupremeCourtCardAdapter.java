package com.indianlawguide.adapters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.indianlawguide.databinding.ItemSupremeCourtCardBinding;
import com.indianlawguide.utils.LocaleHelper;
import com.indianlawguide.utils.SupremeCourtApiService.SupremeCourtItem;

import java.util.ArrayList;
import java.util.List;

public class SupremeCourtCardAdapter extends RecyclerView.Adapter<SupremeCourtCardAdapter.SciViewHolder> {

    private final List<SupremeCourtItem> items = new ArrayList<>();

    public void setItems(List<SupremeCourtItem> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SciViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemSupremeCourtCardBinding binding = ItemSupremeCourtCardBinding.inflate(
            LayoutInflater.from(parent.getContext()),
            parent,
            false
        );
        return new SciViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull SciViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class SciViewHolder extends RecyclerView.ViewHolder {
        private final ItemSupremeCourtCardBinding binding;

        SciViewHolder(ItemSupremeCourtCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(SupremeCourtItem item) {
            Context context = itemView.getContext();
            boolean isHindi = LocaleHelper.isHindi(context);

            binding.tvSciTitle.setText(item.getTitle(context));
            binding.tvSciRuleReference.setText(item.getRuleOrArticle());
            binding.tvSciSummary.setText(item.getSummary(context));

            binding.tvSciSourceLink.setText(isHindi ? "आधिकारिक सुप्रीम कोर्ट रिकॉर्ड देखें →" : "View Official SCI Record →");
            binding.tvSciBadge.setText(isHindi ? "🏛️ सुप्रीम कोर्ट नियम / आदेश" : "🏛️ SCI Rule / Order");

            binding.tvSciSourceLink.setOnClickListener(v -> {
                String url = item.getSourceUrl();
                if (url != null && !url.isEmpty()) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    context.startActivity(intent);
                }
            });

            binding.getRoot().setOnClickListener(v -> {
                String url = item.getSourceUrl();
                if (url != null && !url.isEmpty()) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    context.startActivity(intent);
                }
            });
        }
    }
}
