package hq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import kq.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class c extends lq.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    private final int f35638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35640d;

    public c(@NonNull String str, int i11, long j11, boolean z11) {
        this.f35637a = str;
        this.f35638b = i11;
        this.f35639c = j11;
        this.f35640d = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (p.a(g(), cVar.g()) && i() == cVar.i() && f() == cVar.f()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.f35640d;
    }

    @NonNull
    public String g() {
        return this.f35637a;
    }

    public final int hashCode() {
        return p.b(g(), Long.valueOf(i()), Boolean.valueOf(f()));
    }

    public long i() {
        long j11 = this.f35639c;
        return j11 == -1 ? this.f35638b : j11;
    }

    @NonNull
    public final String toString() {
        p.a aVarC = p.c(this);
        aVarC.a("name", g());
        aVarC.a("version", Long.valueOf(i()));
        aVarC.a("is_fully_rolled_out", Boolean.valueOf(f()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.u(parcel, 1, g(), false);
        lq.b.n(parcel, 2, this.f35638b);
        lq.b.r(parcel, 3, i());
        lq.b.c(parcel, 4, f());
        lq.b.b(parcel, iA);
    }

    public c(@NonNull String str, long j11) {
        this(str, -1, j11, false);
    }
}
