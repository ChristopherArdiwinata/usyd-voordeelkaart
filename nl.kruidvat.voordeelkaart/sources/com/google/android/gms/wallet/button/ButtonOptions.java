package com.google.android.gms.wallet.button;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import kq.p;
import kq.q;
import lq.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ButtonOptions extends lq.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ButtonOptions> CREATOR = new com.google.android.gms.wallet.button.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f16990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f16991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f16992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f16993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f16994e = false;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
    public final class a {
        /* synthetic */ a(ur.a aVar) {
        }

        @NonNull
        public ButtonOptions a() {
            return ButtonOptions.this;
        }

        @NonNull
        public a b(@NonNull String str) {
            ButtonOptions.this.f16993d = str;
            return this;
        }

        @NonNull
        public a c(int i11) {
            ButtonOptions.this.f16991b = i11;
            return this;
        }

        @NonNull
        public a d(int i11) {
            ButtonOptions.this.f16990a = i11;
            return this;
        }

        @NonNull
        public a e(int i11) {
            ButtonOptions buttonOptions = ButtonOptions.this;
            buttonOptions.f16992c = i11;
            buttonOptions.f16994e = true;
            return this;
        }
    }

    private ButtonOptions() {
    }

    @NonNull
    public static a y() {
        return new ButtonOptions().new a(null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ButtonOptions) {
            ButtonOptions buttonOptions = (ButtonOptions) obj;
            if (p.a(Integer.valueOf(this.f16990a), Integer.valueOf(buttonOptions.f16990a)) && p.a(Integer.valueOf(this.f16991b), Integer.valueOf(buttonOptions.f16991b)) && p.a(Integer.valueOf(this.f16992c), Integer.valueOf(buttonOptions.f16992c)) && p.a(this.f16993d, buttonOptions.f16993d)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String f() {
        return this.f16993d;
    }

    public int g() {
        return this.f16991b;
    }

    public int hashCode() {
        return p.b(Integer.valueOf(this.f16990a));
    }

    public int i() {
        return this.f16990a;
    }

    public int w() {
        return this.f16992c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        int iA = b.a(parcel);
        b.n(parcel, 1, i());
        b.n(parcel, 2, g());
        b.n(parcel, 3, w());
        b.u(parcel, 4, f(), false);
        b.b(parcel, iA);
    }

    ButtonOptions(int i11, int i12, int i13, String str) {
        this.f16990a = ((Integer) q.l(Integer.valueOf(i11))).intValue();
        this.f16991b = ((Integer) q.l(Integer.valueOf(i12))).intValue();
        this.f16992c = ((Integer) q.l(Integer.valueOf(i13))).intValue();
        this.f16993d = (String) q.l(str);
    }
}
