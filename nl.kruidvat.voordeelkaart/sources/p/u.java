package p;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class u extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONArray f59200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f59201e;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f59202u;

        public a(View view) {
            super(view);
            this.f59202u = (TextView) view.findViewById(ry.d.W5);
        }
    }

    public u(@NonNull JSONArray jSONArray, @NonNull String str) {
        this.f59200d = jSONArray;
        this.f59201e = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f59200d.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(@NonNull RecyclerView.g0 g0Var, int i11) {
        a aVar = (a) g0Var;
        aVar.I(false);
        try {
            aVar.f59202u.setText(this.f59200d.getJSONObject(aVar.k()).getString("name"));
            aVar.f59202u.setTextColor(Color.parseColor(this.f59201e));
            TextView textView = aVar.f59202u;
            String str = this.f59201e;
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.E, viewGroup, false));
    }
}
