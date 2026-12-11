package com.example.ipfish;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.ipfish.databinding.ItemFishBinding;
import com.example.ipfish.model.Fish;
import java.util.List;

public class FishAdapter extends RecyclerView.Adapter<FishAdapter.FishViewHolder> {

    private List<Fish> fishList;
    private OnFishClickListener clickListener;

    public interface OnFishClickListener {
        void onFishClick(Fish fish);
        void onFavoriteClick(Fish fish, int position);
    }

    public FishAdapter(List<Fish> fishList, OnFishClickListener clickListener) {
        this.fishList = fishList;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public FishViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFishBinding binding = ItemFishBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new FishViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull FishViewHolder holder, int position) {
        Fish fish = fishList.get(position);
        holder.binding.tvName.setText(fish.getName());
        holder.binding.imgFish.setImageResource(fish.getImageResId());

        // Меняем иконку звездочки
        if (fish.isFavorite()) {
            holder.binding.imgFavorite.setImageResource(R.drawable.ic_star_filled);
        } else {
            holder.binding.imgFavorite.setImageResource(R.drawable.ic_star_empty);
        }

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onFishClick(fish);
        });

        holder.binding.imgFavorite.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onFavoriteClick(fish, position);
        });
    }

    @Override
    public int getItemCount() {
        return fishList.size();
    }

    public static class FishViewHolder extends RecyclerView.ViewHolder {
        public ItemFishBinding binding;
        public FishViewHolder(ItemFishBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}