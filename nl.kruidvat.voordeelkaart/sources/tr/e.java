package tr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends lq.a {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new s0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f74070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f74071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f74072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f74073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f74074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f74075f;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
    @Deprecated
    public final class a {
        /* synthetic */ a(r0 r0Var) {
        }

        @NonNull
        public e a() {
            return e.this;
        }
    }

    e() {
    }

    @NonNull
    public static e f(@NonNull String str) {
        a aVarG = g();
        e.this.f74075f = (String) kq.q.m(str, "isReadyToPayRequestJson cannot be null!");
        return aVarG.a();
    }

    @NonNull
    @Deprecated
    public static a g() {
        return new e().new a(null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.p(parcel, 2, this.f74070a, false);
        lq.b.u(parcel, 4, this.f74071b, false);
        lq.b.u(parcel, 5, this.f74072c, false);
        lq.b.p(parcel, 6, this.f74073d, false);
        lq.b.c(parcel, 7, this.f74074e);
        lq.b.u(parcel, 8, this.f74075f, false);
        lq.b.b(parcel, iA);
    }

    e(ArrayList arrayList, String str, String str2, ArrayList arrayList2, boolean z11, String str3) {
        this.f74070a = arrayList;
        this.f74071b = str;
        this.f74072c = str2;
        this.f74073d = arrayList2;
        this.f74074e = z11;
        this.f74075f = str3;
    }
}
