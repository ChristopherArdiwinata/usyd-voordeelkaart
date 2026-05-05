package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f6457a = versionedParcel.p(iconCompat.f6457a, 1);
        iconCompat.f6459c = versionedParcel.j(iconCompat.f6459c, 2);
        iconCompat.f6460d = versionedParcel.r(iconCompat.f6460d, 3);
        iconCompat.f6461e = versionedParcel.p(iconCompat.f6461e, 4);
        iconCompat.f6462f = versionedParcel.p(iconCompat.f6462f, 5);
        iconCompat.f6463g = (ColorStateList) versionedParcel.r(iconCompat.f6463g, 6);
        iconCompat.f6465i = versionedParcel.t(iconCompat.f6465i, 7);
        iconCompat.f6466j = versionedParcel.t(iconCompat.f6466j, 8);
        iconCompat.k();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.l(versionedParcel.f());
        int i11 = iconCompat.f6457a;
        if (-1 != i11) {
            versionedParcel.F(i11, 1);
        }
        byte[] bArr = iconCompat.f6459c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f6460d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i12 = iconCompat.f6461e;
        if (i12 != 0) {
            versionedParcel.F(i12, 4);
        }
        int i13 = iconCompat.f6462f;
        if (i13 != 0) {
            versionedParcel.F(i13, 5);
        }
        ColorStateList colorStateList = iconCompat.f6463g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f6465i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f6466j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
