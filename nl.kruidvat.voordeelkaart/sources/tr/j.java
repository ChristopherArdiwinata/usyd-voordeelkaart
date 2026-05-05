package tr;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends lq.a {

    @NonNull
    public static final Parcelable.Creator<j> CREATOR = new z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f74114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f74115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f74116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f74117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    t f74118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList f74119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    l f74120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    u f74121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f74122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f74123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    byte[] f74124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Bundle f74125l;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
    @Deprecated
    public final class a {
        /* synthetic */ a(y yVar) {
        }

        @NonNull
        public j a() {
            j jVar = j.this;
            if (jVar.f74123j == null && jVar.f74124k == null) {
                kq.q.m(jVar.f74119f, "Allowed payment methods must be set! You can set it through addAllowedPaymentMethod() or addAllowedPaymentMethods() in the PaymentDataRequest Builder.");
                kq.q.m(j.this.f74116c, "Card requirements must be set!");
                j jVar2 = j.this;
                if (jVar2.f74120g != null) {
                    kq.q.m(jVar2.f74121h, "Transaction info must be set if paymentMethodTokenizationParameters is set!");
                }
            }
            return j.this;
        }
    }

    private j() {
        this.f74122i = true;
    }

    @NonNull
    public static j f(@NonNull String str) {
        a aVarG = g();
        j.this.f74123j = (String) kq.q.m(str, "paymentDataRequestJson cannot be null!");
        return aVarG.a();
    }

    @NonNull
    @Deprecated
    public static a g() {
        return new j().new a(null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = lq.b.a(parcel);
        lq.b.c(parcel, 1, this.f74114a);
        lq.b.c(parcel, 2, this.f74115b);
        lq.b.t(parcel, 3, this.f74116c, i11, false);
        lq.b.c(parcel, 4, this.f74117d);
        lq.b.t(parcel, 5, this.f74118e, i11, false);
        lq.b.p(parcel, 6, this.f74119f, false);
        lq.b.t(parcel, 7, this.f74120g, i11, false);
        lq.b.t(parcel, 8, this.f74121h, i11, false);
        lq.b.c(parcel, 9, this.f74122i);
        lq.b.u(parcel, 10, this.f74123j, false);
        lq.b.e(parcel, 11, this.f74125l, false);
        lq.b.g(parcel, 12, this.f74124k, false);
        lq.b.b(parcel, iA);
    }

    j(boolean z11, boolean z12, c cVar, boolean z13, t tVar, ArrayList arrayList, l lVar, u uVar, boolean z14, String str, byte[] bArr, Bundle bundle) {
        this.f74114a = z11;
        this.f74115b = z12;
        this.f74116c = cVar;
        this.f74117d = z13;
        this.f74118e = tVar;
        this.f74119f = arrayList;
        this.f74120g = lVar;
        this.f74121h = uVar;
        this.f74122i = z14;
        this.f74123j = str;
        this.f74124k = bArr;
        this.f74125l = bundle;
    }
}
