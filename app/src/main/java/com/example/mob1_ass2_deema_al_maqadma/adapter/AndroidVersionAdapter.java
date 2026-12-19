package com.example.mob1_ass2_deema_al_maqadma.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob1_ass2_deema_al_maqadma.R;
import com.example.mob1_ass2_deema_al_maqadma.model.AndroidVersion;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private final Context context;
    private List<AndroidVersion> versionList;

    public AndroidVersionAdapter(Context context, List<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        CardView cardItem;
        ImageView ivLogo;
        TextView tvCodeName, tvVersionNumber;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardItem = itemView.findViewById(R.id.cardItem);
            ivLogo = itemView.findViewById(R.id.ivLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersionNumber = itemView.findViewById(R.id.tvVersionNumber);
        }
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_android_version, parent, false);
        return new VersionViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion current = versionList.get(position);

        // تعبئة البيانات
        holder.tvCodeName.setText(current.getCodeName());
        holder.tvVersionNumber.setText("Version " + current.getVersion());
        holder.ivLogo.setImageResource(current.getImageResId());

        // المهمة المتقدمة 1: تلوين الصفوف بالتناوب (Alternate Row Colors)
        if (position % 2 == 0) {
            holder.cardItem.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_even));
        } else {
            holder.cardItem.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_odd));
        }

        // المهمة 5: التعامل مع النقر على العنصر
        holder.itemView.setOnClickListener(v -> {
            String message = "You selected: " + current.getCodeName() + " (" + current.getVersion() + ")";
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    // دالة لتحديث البيانات عند الترتيب
    @SuppressLint("NotifyDataSetChanged")
    public void updateData(List<AndroidVersion> newList) {
        this.versionList = newList;
        notifyDataSetChanged();
    }
}