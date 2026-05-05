package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Redirect.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0018¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/Redirect;", "Landroid/os/Parcelable;", "", "redirectStatus", "", "url", "", "useForward", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(Ljava/lang/Double;Ljava/lang/String;Z)Lcom/ovolab/asw/consumer2/network/model/Redirect;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getRedirectStatus", "Ljava/lang/String;", "getUrl", "Z", "getUseForward", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Redirect implements Parcelable {
    public static final Parcelable.Creator<Redirect> CREATOR = new Creator();

    @SerializedName("redirectStatus")
    private final Double redirectStatus;

    @SerializedName("url")
    private final String url;

    @SerializedName("useForward")
    private final boolean useForward;

    /* JADX INFO: compiled from: Redirect.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Redirect> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Redirect createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Redirect(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Redirect[] newArray(int i11) {
            return new Redirect[i11];
        }
    }

    public Redirect(Double d11, String str, boolean z11) {
        this.redirectStatus = d11;
        this.url = str;
        this.useForward = z11;
    }

    public static /* synthetic */ Redirect copy$default(Redirect redirect, Double d11, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = redirect.redirectStatus;
        }
        if ((i11 & 2) != 0) {
            str = redirect.url;
        }
        if ((i11 & 4) != 0) {
            z11 = redirect.useForward;
        }
        return redirect.copy(d11, str, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getRedirectStatus() {
        return this.redirectStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUseForward() {
        return this.useForward;
    }

    public final Redirect copy(Double redirectStatus, String url, boolean useForward) {
        return new Redirect(redirectStatus, url, useForward);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Redirect)) {
            return false;
        }
        Redirect redirect = (Redirect) other;
        return s.e(this.redirectStatus, redirect.redirectStatus) && s.e(this.url, redirect.url) && this.useForward == redirect.useForward;
    }

    public final Double getRedirectStatus() {
        return this.redirectStatus;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getUseForward() {
        return this.useForward;
    }

    public int hashCode() {
        Double d11 = this.redirectStatus;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        String str = this.url;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.useForward);
    }

    public String toString() {
        return "Redirect(redirectStatus=" + this.redirectStatus + ", url=" + this.url + ", useForward=" + this.useForward + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Double d11 = this.redirectStatus;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.url);
        dest.writeInt(this.useForward ? 1 : 0);
    }
}
