package lq;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static int A(Parcel parcel, int i11) {
        parcel.writeInt(i11 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void B(Parcel parcel, int i11) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i11 - 4);
        parcel.writeInt(iDataPosition - i11);
        parcel.setDataPosition(iDataPosition);
    }

    private static void C(Parcel parcel, Parcelable parcelable, int i11) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i11);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static int a(@NonNull Parcel parcel) {
        return A(parcel, 20293);
    }

    public static void b(@NonNull Parcel parcel, int i11) {
        B(parcel, i11);
    }

    public static void c(@NonNull Parcel parcel, int i11, boolean z11) {
        z(parcel, i11, 4);
        parcel.writeInt(z11 ? 1 : 0);
    }

    public static void d(@NonNull Parcel parcel, int i11, @NonNull Boolean bool, boolean z11) {
        if (bool != null) {
            z(parcel, i11, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z11) {
            z(parcel, i11, 0);
        }
    }

    public static void e(@NonNull Parcel parcel, int i11, @NonNull Bundle bundle, boolean z11) {
        if (bundle == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeBundle(bundle);
            B(parcel, iA);
        }
    }

    public static void f(@NonNull Parcel parcel, int i11, byte b11) {
        z(parcel, i11, 4);
        parcel.writeInt(b11);
    }

    public static void g(@NonNull Parcel parcel, int i11, @NonNull byte[] bArr, boolean z11) {
        if (bArr == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeByteArray(bArr);
            B(parcel, iA);
        }
    }

    public static void h(@NonNull Parcel parcel, int i11, @NonNull byte[][] bArr, boolean z11) {
        if (bArr == null) {
            if (z11) {
                z(parcel, i11, 0);
                return;
            }
            return;
        }
        int iA = A(parcel, i11);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        B(parcel, iA);
    }

    public static void i(@NonNull Parcel parcel, int i11, double d11) {
        z(parcel, i11, 8);
        parcel.writeDouble(d11);
    }

    public static void j(@NonNull Parcel parcel, int i11, @NonNull Double d11, boolean z11) {
        if (d11 != null) {
            z(parcel, i11, 8);
            parcel.writeDouble(d11.doubleValue());
        } else if (z11) {
            z(parcel, i11, 0);
        }
    }

    public static void k(@NonNull Parcel parcel, int i11, float f11) {
        z(parcel, i11, 4);
        parcel.writeFloat(f11);
    }

    public static void l(@NonNull Parcel parcel, int i11, @NonNull Float f11, boolean z11) {
        if (f11 != null) {
            z(parcel, i11, 4);
            parcel.writeFloat(f11.floatValue());
        } else if (z11) {
            z(parcel, i11, 0);
        }
    }

    public static void m(@NonNull Parcel parcel, int i11, @NonNull IBinder iBinder, boolean z11) {
        if (iBinder == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeStrongBinder(iBinder);
            B(parcel, iA);
        }
    }

    public static void n(@NonNull Parcel parcel, int i11, int i12) {
        z(parcel, i11, 4);
        parcel.writeInt(i12);
    }

    public static void o(@NonNull Parcel parcel, int i11, @NonNull int[] iArr, boolean z11) {
        if (iArr == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeIntArray(iArr);
            B(parcel, iA);
        }
    }

    public static void p(@NonNull Parcel parcel, int i11, @NonNull List<Integer> list, boolean z11) {
        if (list == null) {
            if (z11) {
                z(parcel, i11, 0);
                return;
            }
            return;
        }
        int iA = A(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            parcel.writeInt(list.get(i12).intValue());
        }
        B(parcel, iA);
    }

    public static void q(@NonNull Parcel parcel, int i11, @NonNull Integer num, boolean z11) {
        if (num != null) {
            z(parcel, i11, 4);
            parcel.writeInt(num.intValue());
        } else if (z11) {
            z(parcel, i11, 0);
        }
    }

    public static void r(@NonNull Parcel parcel, int i11, long j11) {
        z(parcel, i11, 8);
        parcel.writeLong(j11);
    }

    public static void s(@NonNull Parcel parcel, int i11, @NonNull Long l11, boolean z11) {
        if (l11 != null) {
            z(parcel, i11, 8);
            parcel.writeLong(l11.longValue());
        } else if (z11) {
            z(parcel, i11, 0);
        }
    }

    public static void t(@NonNull Parcel parcel, int i11, @NonNull Parcelable parcelable, int i12, boolean z11) {
        if (parcelable == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcelable.writeToParcel(parcel, i12);
            B(parcel, iA);
        }
    }

    public static void u(@NonNull Parcel parcel, int i11, @NonNull String str, boolean z11) {
        if (str == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeString(str);
            B(parcel, iA);
        }
    }

    public static void v(@NonNull Parcel parcel, int i11, @NonNull String[] strArr, boolean z11) {
        if (strArr == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeStringArray(strArr);
            B(parcel, iA);
        }
    }

    public static void w(@NonNull Parcel parcel, int i11, @NonNull List<String> list, boolean z11) {
        if (list == null) {
            if (z11) {
                z(parcel, i11, 0);
            }
        } else {
            int iA = A(parcel, i11);
            parcel.writeStringList(list);
            B(parcel, iA);
        }
    }

    public static <T extends Parcelable> void x(@NonNull Parcel parcel, int i11, @NonNull T[] tArr, int i12, boolean z11) {
        if (tArr == null) {
            if (z11) {
                z(parcel, i11, 0);
                return;
            }
            return;
        }
        int iA = A(parcel, i11);
        parcel.writeInt(tArr.length);
        for (T t11 : tArr) {
            if (t11 == null) {
                parcel.writeInt(0);
            } else {
                C(parcel, t11, i12);
            }
        }
        B(parcel, iA);
    }

    public static <T extends Parcelable> void y(@NonNull Parcel parcel, int i11, @NonNull List<T> list, boolean z11) {
        if (list == null) {
            if (z11) {
                z(parcel, i11, 0);
                return;
            }
            return;
        }
        int iA = A(parcel, i11);
        int size = list.size();
        parcel.writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            T t11 = list.get(i12);
            if (t11 == null) {
                parcel.writeInt(0);
            } else {
                C(parcel, t11, 0);
            }
        }
        B(parcel, iA);
    }

    private static void z(Parcel parcel, int i11, int i12) {
        parcel.writeInt(i11 | (i12 << 16));
    }
}
