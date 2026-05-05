package hr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends lq.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f35662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35664c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList f35665a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f35666b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35667c = false;

        @NonNull
        public a a(@NonNull LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.f35665a.add(locationRequest);
            }
            return this;
        }

        @NonNull
        public g b() {
            return new g(this.f35665a, this.f35666b, this.f35667c);
        }

        @NonNull
        public a c(boolean z11) {
            this.f35666b = z11;
            return this;
        }
    }

    g(List list, boolean z11, boolean z12) {
        this.f35662a = list;
        this.f35663b = z11;
        this.f35664c = z12;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        List list = this.f35662a;
        int iA = lq.b.a(parcel);
        lq.b.y(parcel, 1, Collections.unmodifiableList(list), false);
        lq.b.c(parcel, 2, this.f35663b);
        lq.b.c(parcel, 3, this.f35664c);
        lq.b.b(parcel, iA);
    }
}
