package kotlin;

import com.adyen.threeds2.R;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import s2.e;

/* JADX INFO: renamed from: p2.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010\u0012J\u000f\u0010%\u001a\u00020\u001cH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u001a\u0010.\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010&¨\u0006/"}, d2 = {"Lp2/d0;", "T", "Lp2/z0;", "", "keys", "", "anchors", "<init>", "(Ljava/util/List;[F)V", "", "j", "([F)F", "i", "anchor", "c", "(Ljava/lang/Object;)F", "", "d", "(Ljava/lang/Object;)Z", "position", "b", "(F)Ljava/lang/Object;", "searchUpwards", "a", "(FZ)Ljava/lang/Object;", "e", "()F", "f", "", "index", "g", "(I)Ljava/lang/Object;", "k", "(I)F", "", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "[F", "I", "h", "size", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2529d0<T> implements InterfaceC2625z0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<T> keys;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float[] anchors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX WARN: Multi-variable type inference failed */
    public C2529d0(List<? extends T> list, float[] fArr) {
        this.keys = list;
        this.anchors = fArr;
        if (!(list.size() == fArr.length)) {
            e.a("DraggableAnchors were constructed with inconsistent key-value sizes. Keys: " + list + " | Anchors: " + n.f1(fArr));
        }
        this.size = fArr.length;
    }

    private final float i(float[] fArr) {
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMax = fArr[0];
        int iO0 = n.o0(fArr);
        int i11 = 1;
        if (1 <= iO0) {
            while (true) {
                fMax = Math.max(fMax, fArr[i11]);
                if (i11 == iO0) {
                    break;
                }
                i11++;
            }
        }
        return fMax;
    }

    private final float j(float[] fArr) {
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMin = fArr[0];
        int iO0 = n.o0(fArr);
        int i11 = 1;
        if (1 <= iO0) {
            while (true) {
                fMin = Math.min(fMin, fArr[i11]);
                if (i11 == iO0) {
                    break;
                }
                i11++;
            }
        }
        return fMin;
    }

    @Override // kotlin.InterfaceC2625z0
    public T a(float position, boolean searchUpwards) {
        float[] fArr = this.anchors;
        int length = fArr.length;
        int i11 = 0;
        int i12 = -1;
        float f11 = Float.POSITIVE_INFINITY;
        int i13 = 0;
        while (i11 < length) {
            float f12 = fArr[i11];
            int i14 = i13 + 1;
            float f13 = searchUpwards ? f12 - position : position - f12;
            if (f13 < 0.0f) {
                f13 = Float.POSITIVE_INFINITY;
            }
            if (f13 <= f11) {
                i12 = i13;
                f11 = f13;
            }
            i11++;
            i13 = i14;
        }
        if (i12 == -1) {
            return null;
        }
        return this.keys.get(i12);
    }

    @Override // kotlin.InterfaceC2625z0
    public T b(float position) {
        float[] fArr = this.anchors;
        int length = fArr.length;
        float f11 = Float.POSITIVE_INFINITY;
        int i11 = 0;
        int i12 = -1;
        int i13 = 0;
        while (i11 < length) {
            int i14 = i13 + 1;
            float fAbs = Math.abs(position - fArr[i11]);
            if (fAbs <= f11) {
                i12 = i13;
                f11 = fAbs;
            }
            i11++;
            i13 = i14;
        }
        if (i12 == -1) {
            return null;
        }
        return this.keys.get(i12);
    }

    @Override // kotlin.InterfaceC2625z0
    public float c(T anchor) {
        int iIndexOf = this.keys.indexOf(anchor);
        float[] fArr = this.anchors;
        return (iIndexOf < 0 || iIndexOf >= fArr.length) ? ((Number) C2553i.f59631b.invoke(Integer.valueOf(iIndexOf))).floatValue() : fArr[iIndexOf];
    }

    @Override // kotlin.InterfaceC2625z0
    public boolean d(T anchor) {
        return this.keys.indexOf(anchor) != -1;
    }

    @Override // kotlin.InterfaceC2625z0
    public float e() {
        return j(this.anchors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2529d0)) {
            return false;
        }
        C2529d0 c2529d0 = (C2529d0) other;
        return s.e(this.keys, c2529d0.keys) && Arrays.equals(this.anchors, c2529d0.anchors) && getSize() == c2529d0.getSize();
    }

    @Override // kotlin.InterfaceC2625z0
    public float f() {
        return i(this.anchors);
    }

    public T g(int index) {
        return (T) u.v0(this.keys, index);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public int getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((this.keys.hashCode() * 31) + Arrays.hashCode(this.anchors)) * 31) + getSize();
    }

    public float k(int index) {
        float[] fArr = this.anchors;
        return (index < 0 || index >= fArr.length) ? ((Number) C2553i.f59631b.invoke(Integer.valueOf(index))).floatValue() : fArr[index];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DraggableAnchors(anchors={");
        int size = getSize();
        for (int i11 = 0; i11 < size; i11++) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(g(i11));
            sb3.append('=');
            sb3.append(k(i11));
            sb2.append(sb3.toString());
            if (i11 < getSize() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("})");
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }
}
