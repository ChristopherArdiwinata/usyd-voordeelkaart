package v5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.r;

/* JADX INFO: compiled from: RectList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011Jg\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJU\u0010\"\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J5\u0010&\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b*\u0010+J5\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J=\u0010.\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J;\u00104\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00042$\u00103\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t02¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b6\u00107J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0003J\r\u00108\u001a\u00020\t¢\u0006\u0004\b8\u0010\u0003R\u0016\u0010:\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0015\u00109R\u0016\u0010>\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0011\u0010@\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b<\u0010?¨\u0006A"}, d2 = {"Lv5/a;", "", "<init>", "()V", "", "actualSize", "currentSize", "", "currentItems", "Ll30/j0;", "l", "(II[J)V", "", "stackMeta", "deltaX", "deltaY", "p", "(JII)V", "value", "t", "r", "b", "parentId", "", "focusable", "gesturable", "hasCallbacks", "parentIndexInRectList", "e", "(IIIIIIZZZI)V", "offsetFromParentX", "offsetFromParentY", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "g", "(IIIIIIZZZ)V", "k", "(I)Z", "m", "(IIIII)Z", "n", "(IZZ)Z", "o", "(IZ)Z", "i", "(IIIII)V", "j", "(IIIIII)V", "h", "(I)V", "Lkotlin/Function4;", "block", "q", "(ILz30/r;)Z", "d", "(I)J", "a", "[J", "items", "stack", "c", "I", "itemsSize", "()I", "size", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public long[] items = new long[192];

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public long[] stack = new long[192];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int itemsSize;

    public static /* synthetic */ void f(a aVar, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11, boolean z12, boolean z13, int i17, int i18, Object obj) {
        if ((i18 & 32) != 0) {
            i16 = -1;
        }
        if ((i18 & 64) != 0) {
            z11 = false;
        }
        if ((i18 & 128) != 0) {
            z12 = false;
        }
        if ((i18 & 256) != 0) {
            z13 = false;
        }
        if ((i18 & 512) != 0) {
            i17 = -1;
        }
        aVar.e(i11, i12, i13, i14, i15, i16, z11, z12, z13, i17);
    }

    private final void l(int actualSize, int currentSize, long[] currentItems) {
        int iMax = Math.max(actualSize * 2, currentSize + 3);
        long[] jArrCopyOf = Arrays.copyOf(currentItems, iMax);
        s.h(jArrCopyOf, "copyOf(...)");
        this.items = jArrCopyOf;
        long[] jArrCopyOf2 = Arrays.copyOf(this.stack, iMax);
        s.h(jArrCopyOf2, "copyOf(...)");
        this.stack = jArrCopyOf2;
    }

    private final void p(long stackMeta, int deltaX, int deltaY) {
        int i11;
        char c11;
        char c12;
        long[] jArr = this.items;
        long[] jArr2 = this.stack;
        c();
        jArr2[0] = stackMeta;
        int i12 = 1;
        while (i12 > 0) {
            i12--;
            long j11 = jArr2[i12];
            int i13 = 33554431;
            int i14 = ((int) j11) & 33554431;
            char c13 = 25;
            int i15 = ((int) (j11 >> 25)) & 33554431;
            char c14 = '2';
            int i16 = ((int) (j11 >> 50)) & 1023;
            int i17 = i16 == 1023 ? this.itemsSize : (i16 * 3) + i15;
            if (i15 < 0) {
                return;
            }
            while (i15 < jArr.length - 2 && i15 < i17) {
                int i18 = i15 + 2;
                long j12 = jArr[i18];
                if ((((int) (j12 >> c13)) & i13) == i14) {
                    long j13 = jArr[i15];
                    int i19 = i15 + 1;
                    i11 = i13;
                    c11 = c13;
                    long j14 = jArr[i19];
                    c12 = c14;
                    jArr[i15] = (((long) (((int) j13) + deltaY)) & 4294967295L) | (((long) (((int) (j13 >> 32)) + deltaX)) << 32);
                    jArr[i19] = (((long) (((int) j14) + deltaY)) & 4294967295L) | (((long) (((int) (j14 >> 32)) + deltaX)) << 32);
                    jArr[i18] = (((j12 >> 63) & 1) << 60) | j12;
                    if ((((int) (j12 >> c12)) & 1023) > 0) {
                        jArr2[i12] = (b.b() & j12) | (((long) ((i15 + 3) & i11)) << c11);
                        i12++;
                    }
                } else {
                    i11 = i13;
                    c11 = c13;
                    c12 = c14;
                }
                i15 += 3;
                i13 = i11;
                c13 = c11;
                c14 = c12;
            }
        }
    }

    public final void a() {
        long[] jArr = this.items;
        int i11 = this.itemsSize;
        for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
            int i13 = i12 + 2;
            jArr[i13] = jArr[i13] & (-1152921504606846977L);
        }
    }

    public final void b() {
        long[] jArr = this.items;
        int i11 = this.itemsSize;
        long[] jArr2 = this.stack;
        int i12 = 0;
        for (int i13 = 0; i13 < jArr.length - 2 && i12 < jArr2.length - 2 && i13 < i11; i13 += 3) {
            int i14 = i13 + 2;
            if (jArr[i14] != b.c()) {
                jArr2[i12] = jArr[i13];
                jArr2[i12 + 1] = jArr[i13 + 1];
                jArr2[i12 + 2] = jArr[i14];
                i12 += 3;
            }
        }
        this.itemsSize = i12;
        this.items = jArr2;
        this.stack = jArr;
    }

    public final int c() {
        return this.itemsSize / 3;
    }

    public final long d(int value) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                return jArr[i13];
            }
        }
        return Long.MAX_VALUE;
    }

    public final void e(int value, int l11, int t11, int r11, int b11, int parentId, boolean focusable, boolean gesturable, boolean hasCallbacks, int parentIndexInRectList) {
        long[] jArr = this.items;
        int i11 = this.itemsSize;
        int i12 = i11 + 3;
        this.itemsSize = i12;
        int length = jArr.length;
        if (length <= i12) {
            l(length, i11, jArr);
        }
        long[] jArr2 = this.items;
        jArr2[i11] = (((long) l11) << 32) | (((long) t11) & 4294967295L);
        jArr2[i11 + 1] = (((long) r11) << 32) | (((long) b11) & 4294967295L);
        int i13 = parentId & 33554431;
        jArr2[i11 + 2] = ((hasCallbacks ? 1L : 0L) << 63) | ((gesturable ? 1L : 0L) << 62) | ((focusable ? 1L : 0L) << 61) | (((long) 1) << 60) | (((long) Math.min(0, 1023)) << 50) | (((long) i13) << 25) | ((long) (value & 33554431));
        if (parentId < 0) {
            return;
        }
        for (int i14 = parentIndexInRectList != -1 ? parentIndexInRectList : i11 - 3; i14 >= 0; i14 -= 3) {
            int i15 = i14 + 2;
            long j11 = jArr2[i15];
            if ((((int) j11) & 33554431) == i13) {
                jArr2[i15] = (j11 & b.a()) | (((long) Math.min((i11 - i14) / 3, 1023)) << 50);
                return;
            }
        }
    }

    public final void g(int value, int parentId, int offsetFromParentX, int offsetFromParentY, int width, int height, boolean focusable, boolean gesturable, boolean hasCallbacks) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == parentId) {
                long j11 = jArr[i13];
                int i14 = ((int) (j11 >> 32)) + offsetFromParentX;
                int i15 = ((int) j11) + offsetFromParentY;
                e(i11, i14, i15, i14 + width, i15 + height, parentId, focusable, gesturable, hasCallbacks, i13);
                return;
            }
        }
    }

    public final void h(int value) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j11 = jArr[i14];
            if ((((int) j11) & 33554431) == i11) {
                jArr[i14] = (((j11 >> 63) & 1) << 60) | j11;
                return;
            }
        }
    }

    public final void i(int value, int l11, int t11, int r11, int b11) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j11 = jArr[i14];
            if ((((int) j11) & 33554431) == i11) {
                long j12 = jArr[i13];
                jArr[i13] = (((long) t11) & 4294967295L) | (((long) l11) << 32);
                int i15 = i13;
                jArr[i13 + 1] = (((long) b11) & 4294967295L) | (((long) r11) << 32);
                jArr[i14] = (((j11 >> 63) & 1) << 60) | j11;
                int i16 = l11 - ((int) (j12 >> 32));
                int i17 = t11 - ((int) j12);
                if ((i16 != 0) || (i17 != 0)) {
                    p((b.b() & j11) | (((long) ((i15 + 3) & 33554431)) << 25), i16, i17);
                    return;
                }
                return;
            }
        }
    }

    public final void j(int value, int parentId, int offsetFromParentX, int offsetFromParentY, int width, int height) {
        int i11;
        long j11;
        int i12 = 33554431;
        int i13 = value & 33554431;
        int i14 = this.itemsSize;
        int i15 = 0;
        for (long[] jArr = this.items; i15 < jArr.length - 2 && i15 < i14; jArr = jArr) {
            if ((((int) jArr[i15 + 2]) & i12) == parentId) {
                long j12 = jArr[i15];
                int i16 = ((int) (j12 >> 32)) + offsetFromParentX;
                int i17 = ((int) j12) + offsetFromParentY;
                int i18 = i16 + width;
                int i19 = i17 + height;
                do {
                    i15 += 3;
                    if (i15 >= jArr.length - 2 || i15 >= i14) {
                        break;
                    }
                    i11 = i15 + 2;
                    j11 = jArr[i11];
                } while ((((int) j11) & i12) != i13);
                int i21 = i12;
                long j13 = jArr[i15];
                int i22 = i16 - ((int) (j13 >> 32));
                int i23 = i17 - ((int) j13);
                long[] jArr2 = jArr;
                jArr2[i15] = (((long) i17) & 4294967295L) | (((long) i16) << 32);
                jArr2[i15 + 1] = (((long) i18) << 32) | (((long) i19) & 4294967295L);
                jArr2[i11] = (((j11 >> 63) & 1) << 60) | j11;
                if (i22 == 0 && i23 == 0) {
                    return;
                }
                p((b.b() & j11) | (((long) ((i15 + 3) & i21)) << 25), i22, i23);
                return;
            }
            i15 += 3;
            i12 = i12;
        }
    }

    public final boolean k(int value) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            if ((((int) jArr[i14]) & 33554431) == i11) {
                jArr[i13] = -1;
                jArr[i13 + 1] = -1;
                jArr[i14] = b.c();
                return true;
            }
        }
        return false;
    }

    public final boolean m(int value, int l11, int t11, int r11, int b11) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j11 = jArr[i14];
            if ((((int) j11) & 33554431) == i11) {
                jArr[i13] = (((long) l11) << 32) | (((long) t11) & 4294967295L);
                jArr[i13 + 1] = (((long) r11) << 32) | (((long) b11) & 4294967295L);
                jArr[i14] = (((j11 >> 63) & 1) << 60) | j11;
                return true;
            }
        }
        return false;
    }

    public final boolean n(int value, boolean focusable, boolean gesturable) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j11 = jArr[i14];
            if ((((int) j11) & 33554431) == i11) {
                jArr[i14] = ((focusable ? 1L : 0L) * 2305843009213693952L) | ((-6917529027641081857L) & j11) | ((gesturable ? 1L : 0L) * 4611686018427387904L);
                return true;
            }
        }
        return false;
    }

    public final boolean o(int value, boolean hasCallbacks) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j11 = jArr[i14];
            if ((((int) j11) & 33554431) == i11) {
                jArr[i14] = ((hasCallbacks ? 1L : 0L) * Long.MIN_VALUE) | (8070450532247928831L & j11) | ((hasCallbacks ? 1L : 0L) * 1152921504606846976L);
                return true;
            }
        }
        return false;
    }

    public final boolean q(int value, r<? super Integer, ? super Integer, ? super Integer, ? super Integer, j0> block) {
        int i11 = value & 33554431;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & 33554431) == i11) {
                long j11 = jArr[i13];
                long j12 = jArr[i13 + 1];
                block.f(Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11), Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) j12));
                return true;
            }
        }
        return false;
    }
}
