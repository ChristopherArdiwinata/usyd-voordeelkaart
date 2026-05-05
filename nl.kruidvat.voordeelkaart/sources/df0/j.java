package df0;

import com.adyen.threeds2.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Huffman.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 ¨\u0006\""}, d2 = {"Ldf0/j;", "", "<init>", "()V", "", "symbol", "code", "codeBitCount", "Ll30/j0;", "a", "(III)V", "Ljf0/h;", "source", "Ljf0/f;", "sink", "c", "(Ljf0/h;Ljf0/f;)V", "bytes", "d", "(Ljf0/h;)I", "Ljf0/g;", "", "byteCount", "b", "(Ljf0/g;JLjf0/f;)V", "", "[I", "CODES", "", "[B", "CODE_BIT_COUNTS", "Ldf0/j$a;", "Ldf0/j$a;", "root", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final byte[] CODE_BIT_COUNTS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f24245a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final int[] CODES = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_tooltipForegroundColor, 252, R.styleable.AppCompatTheme_tooltipFrameBackground, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, R.styleable.AppCompatTheme_viewInflaterClass, R.styleable.AppCompatTheme_windowActionBar, 40, 41, 42, 7, 43, R.styleable.AppCompatTheme_windowActionBarOverlay, 44, 8, 9, 45, R.styleable.AppCompatTheme_windowActionModeOverlay, R.styleable.AppCompatTheme_windowFixedHeightMajor, R.styleable.AppCompatTheme_windowFixedHeightMinor, R.styleable.AppCompatTheme_windowFixedWidthMajor, R.styleable.AppCompatTheme_windowFixedWidthMinor, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final a root = new a();

    static {
        byte[] bArr = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        CODE_BIT_COUNTS = bArr;
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            f24245a.a(i11, CODES[i11], CODE_BIT_COUNTS[i11]);
        }
    }

    private j() {
    }

    private final void a(int symbol, int code, int codeBitCount) {
        a aVar = new a(symbol, codeBitCount);
        a aVar2 = root;
        while (codeBitCount > 8) {
            codeBitCount -= 8;
            int i11 = (code >>> codeBitCount) & 255;
            a[] children = aVar2.getChildren();
            s.f(children);
            a aVar3 = children[i11];
            if (aVar3 == null) {
                aVar3 = new a();
                children[i11] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i12 = 8 - codeBitCount;
        int i13 = (code << i12) & 255;
        a[] children2 = aVar2.getChildren();
        s.f(children2);
        n.y(children2, aVar, i13, (1 << i12) + i13);
    }

    public final void b(jf0.g source, long byteCount, jf0.f sink) throws IOException {
        s.i(source, "source");
        s.i(sink, "sink");
        a aVar = root;
        int iD = 0;
        int terminalBitCount = 0;
        for (long j11 = 0; j11 < byteCount; j11++) {
            iD = (iD << 8) | we0.d.d(source.readByte(), 255);
            terminalBitCount += 8;
            while (terminalBitCount >= 8) {
                a[] children = aVar.getChildren();
                s.f(children);
                aVar = children[(iD >>> (terminalBitCount - 8)) & 255];
                s.f(aVar);
                if (aVar.getChildren() == null) {
                    sink.writeByte(aVar.getSymbol());
                    terminalBitCount -= aVar.getTerminalBitCount();
                    aVar = root;
                } else {
                    terminalBitCount -= 8;
                }
            }
        }
        while (terminalBitCount > 0) {
            a[] children2 = aVar.getChildren();
            s.f(children2);
            a aVar2 = children2[(iD << (8 - terminalBitCount)) & 255];
            s.f(aVar2);
            if (aVar2.getChildren() != null || aVar2.getTerminalBitCount() > terminalBitCount) {
                return;
            }
            sink.writeByte(aVar2.getSymbol());
            terminalBitCount -= aVar2.getTerminalBitCount();
            aVar = root;
        }
    }

    public final void c(jf0.h source, jf0.f sink) throws IOException {
        s.i(source, "source");
        s.i(sink, "sink");
        int iF = source.F();
        long j11 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < iF; i12++) {
            int iD = we0.d.d(source.i(i12), 255);
            int i13 = CODES[iD];
            byte b11 = CODE_BIT_COUNTS[iD];
            j11 = (j11 << b11) | ((long) i13);
            i11 += b11;
            while (i11 >= 8) {
                i11 -= 8;
                sink.writeByte((int) (j11 >> i11));
            }
        }
        if (i11 > 0) {
            sink.writeByte((int) ((j11 << (8 - i11)) | (255 >>> i11)));
        }
    }

    public final int d(jf0.h bytes) {
        s.i(bytes, "bytes");
        int iF = bytes.F();
        long j11 = 0;
        for (int i11 = 0; i11 < iF; i11++) {
            j11 += (long) CODE_BIT_COUNTS[we0.d.d(bytes.i(i11), 255)];
        }
        return (int) ((j11 + ((long) 7)) >> 3);
    }

    /* JADX INFO: compiled from: Huffman.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007R!\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Ldf0/j$a;", "", "<init>", "()V", "", "symbol", "bits", "(II)V", "", "a", "[Ldf0/j$a;", "()[Ldf0/j$a;", "children", "b", "I", "()I", "c", "terminalBitCount", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final a[] children;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int symbol;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int terminalBitCount;

        public a() {
            this.children = new a[256];
            this.symbol = 0;
            this.terminalBitCount = 0;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a[] getChildren() {
            return this.children;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getSymbol() {
            return this.symbol;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getTerminalBitCount() {
            return this.terminalBitCount;
        }

        public a(int i11, int i12) {
            this.children = null;
            this.symbol = i11;
            int i13 = i12 & 7;
            this.terminalBitCount = i13 == 0 ? 8 : i13;
        }
    }
}
