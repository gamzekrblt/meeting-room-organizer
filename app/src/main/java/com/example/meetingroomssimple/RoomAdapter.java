package com.example.meetingroomssimple;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class RoomAdapter extends ArrayAdapter<Room> {

    private Context ctx;
    private List<Room> roomList;

    public RoomAdapter(@NonNull Context context, List<Room> list) {
        super(context, 0, list);
        this.ctx = context;
        this.roomList = list;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView,
                        @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(ctx)
                    .inflate(R.layout.item_room, parent, false);
        }

        Room room = roomList.get(position);

        TextView tvName = convertView.findViewById(R.id.tvRoomName);
        TextView tvCapacity = convertView.findViewById(R.id.tvRoomCapacity);
        TextView tvProjector = convertView.findViewById(R.id.tvProjector);

        tvName.setText(room.getName());
        tvCapacity.setText("Capacity: " + room.getCapacity());
        tvProjector.setText(room.hasProjector() ? "Projector: Available" : "Projector: Not available");

        return convertView;
    }
}
