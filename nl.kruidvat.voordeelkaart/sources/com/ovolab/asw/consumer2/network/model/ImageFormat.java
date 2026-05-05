package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ImageResource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/ImageFormat;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "ZOOM", "PRODUCT", "THUMBNAIL", "CARTICON", "LIST", "PLP", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ImageFormat implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ImageFormat[] $VALUES;
    public static final Parcelable.Creator<ImageFormat> CREATOR;

    @SerializedName("zoom")
    public static final ImageFormat ZOOM = new ImageFormat("ZOOM", 0);

    @SerializedName("product")
    public static final ImageFormat PRODUCT = new ImageFormat("PRODUCT", 1);

    @SerializedName("thumbnail")
    public static final ImageFormat THUMBNAIL = new ImageFormat("THUMBNAIL", 2);

    @SerializedName("cartIcon")
    public static final ImageFormat CARTICON = new ImageFormat("CARTICON", 3);

    @SerializedName("list")
    public static final ImageFormat LIST = new ImageFormat("LIST", 4);

    @SerializedName("plp")
    public static final ImageFormat PLP = new ImageFormat("PLP", 5);

    private static final /* synthetic */ ImageFormat[] $values() {
        return new ImageFormat[]{ZOOM, PRODUCT, THUMBNAIL, CARTICON, LIST, PLP};
    }

    static {
        ImageFormat[] imageFormatArr$values = $values();
        $VALUES = imageFormatArr$values;
        $ENTRIES = b.a(imageFormatArr$values);
        CREATOR = new Parcelable.Creator<ImageFormat>() { // from class: com.ovolab.asw.consumer2.network.model.ImageFormat.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ImageFormat createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return ImageFormat.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ImageFormat[] newArray(int i11) {
                return new ImageFormat[i11];
            }
        };
    }

    private ImageFormat(String str, int i11) {
    }

    public static a<ImageFormat> getEntries() {
        return $ENTRIES;
    }

    public static ImageFormat valueOf(String str) {
        return (ImageFormat) Enum.valueOf(ImageFormat.class, str);
    }

    public static ImageFormat[] values() {
        return (ImageFormat[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
