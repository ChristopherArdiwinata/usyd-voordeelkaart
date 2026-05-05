package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.EnumC2622y1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.o;
import l6.u;
import o4.e;

/* JADX INFO: renamed from: y2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeasuredPage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u00100\u001a\u0004\b,\u00101R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00102R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00104R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u0017\u0010:\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b*\u0010)R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010\u001a\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u00028\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b@\u0010'\u001a\u0004\bA\u0010)R\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010'R\u0018\u0010E\u001a\u00020\u0002*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010D¨\u0006F"}, d2 = {"Ly2/m;", "Ly2/n;", "", "index", "size", "", "Ll5/s1;", "placeables", "Ll6/o;", "visualOffset", "", "key", "Lp2/y1;", "orientation", "Lo4/e$b;", "horizontalAlignment", "Lo4/e$c;", "verticalAlignment", "Ll6/u;", "layoutDirection", "", "reverseLayout", "<init>", "(IILjava/util/List;JLjava/lang/Object;Lp2/y1;Lo4/e$b;Lo4/e$c;Ll6/u;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "(I)J", "offset", "layoutWidth", "layoutHeight", "Ll30/j0;", "h", "(III)V", "Ll5/s1$a;", "scope", "g", "(Ll5/s1$a;)V", "delta", "a", "(I)V", "I", "getIndex", "()I", "b", "f", "c", "Ljava/util/List;", "d", "J", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Lo4/e$b;", "Lo4/e$c;", "Ll6/u;", "i", "Z", "j", "isVertical", "k", "crossAxisSize", "", "l", "[I", "placeableOffsets", "value", "m", "getOffset", "n", "mainAxisLayoutSize", "(Ll5/s1;)I", "mainAxisSize", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3758m implements InterfaceC3761n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<AbstractC2444s1> placeables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Object key;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e.b horizontalAlignment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final e.c verticalAlignment;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final u layoutDirection;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int[] placeableOffsets;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int offset;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int mainAxisLayoutSize;

    public /* synthetic */ C3758m(int i11, int i12, List list, long j11, Object obj, EnumC2622y1 enumC2622y1, e.b bVar, e.c cVar, u uVar, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, list, j11, obj, enumC2622y1, bVar, cVar, uVar, z11);
    }

    private final int d(AbstractC2444s1 abstractC2444s1) {
        return this.isVertical ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    private final long e(int index) {
        int[] iArr = this.placeableOffsets;
        int i11 = index * 2;
        return o.d((((long) iArr[i11]) << 32) | (((long) iArr[i11 + 1]) & 4294967295L));
    }

    public final void a(int delta) {
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i11 = 0; i11 < length; i11++) {
            boolean z11 = this.isVertical;
            if ((z11 && i11 % 2 == 1) || (!z11 && i11 % 2 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i11] = iArr[i11] + delta;
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public Object getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final void g(AbstractC2444s1.a scope) {
        AbstractC2444s1.a aVar;
        int i11 = 0;
        if (!(this.mainAxisLayoutSize != Integer.MIN_VALUE)) {
            s2.e.a("position() should be called first");
        }
        int size = this.placeables.size();
        while (i11 < size) {
            AbstractC2444s1 abstractC2444s1 = this.placeables.get(i11);
            long jE = e(i11);
            if (this.reverseLayout) {
                jE = o.d((((long) (this.isVertical ? o.i(jE) : (this.mainAxisLayoutSize - o.i(jE)) - d(abstractC2444s1))) << 32) | (((long) (this.isVertical ? (this.mainAxisLayoutSize - o.j(jE)) - d(abstractC2444s1) : o.j(jE))) & 4294967295L));
            }
            long jM = o.m(jE, this.visualOffset);
            if (this.isVertical) {
                aVar = scope;
                AbstractC2444s1.a.l0(aVar, abstractC2444s1, jM, 0.0f, null, 6, null);
            } else {
                aVar = scope;
                AbstractC2444s1.a.W(aVar, abstractC2444s1, jM, 0.0f, null, 6, null);
            }
            i11++;
            scope = aVar;
        }
    }

    @Override // kotlin.InterfaceC3761n
    public int getIndex() {
        return this.index;
    }

    @Override // kotlin.InterfaceC3761n
    public int getOffset() {
        return this.offset;
    }

    public final void h(int offset, int layoutWidth, int layoutHeight) {
        int i11;
        this.offset = offset;
        this.mainAxisLayoutSize = this.isVertical ? layoutHeight : layoutWidth;
        List<AbstractC2444s1> list = this.placeables;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            AbstractC2444s1 abstractC2444s1 = list.get(i12);
            int i13 = i12 * 2;
            if (this.isVertical) {
                int[] iArr = this.placeableOffsets;
                e.b bVar = this.horizontalAlignment;
                if (bVar == null) {
                    s2.e.b("null horizontalAlignment");
                    throw new KotlinNothingValueException();
                }
                iArr[i13] = bVar.a(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i13 + 1] = offset;
                i11 = abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i13] = offset;
                int i14 = i13 + 1;
                e.c cVar = this.verticalAlignment;
                if (cVar == null) {
                    s2.e.b("null verticalAlignment");
                    throw new KotlinNothingValueException();
                }
                iArr2[i14] = cVar.a(abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), layoutHeight);
                i11 = abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            offset += i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C3758m(int i11, int i12, List<? extends AbstractC2444s1> list, long j11, Object obj, EnumC2622y1 enumC2622y1, e.b bVar, e.c cVar, u uVar, boolean z11) {
        this.index = i11;
        this.size = i12;
        this.placeables = list;
        this.visualOffset = j11;
        this.key = obj;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
        this.layoutDirection = uVar;
        this.reverseLayout = z11;
        this.isVertical = enumC2622y1 == EnumC2622y1.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i13 = 0; i13 < size; i13++) {
            AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) list.get(i13);
            iMax = Math.max(iMax, !this.isVertical ? abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC2444s1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        }
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
    }
}
