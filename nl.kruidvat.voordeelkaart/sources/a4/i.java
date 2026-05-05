package a4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f40.k;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3829f4;
import kotlin.Metadata;
import kotlin.SlotWriter;
import kotlin.collections.n;

/* JADX INFO: compiled from: Operations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0007\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010$\u001a\u00020\t2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0017¢\u0006\u0004\b'\u0010(R\"\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130)8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u0012\u0010*\u0012\u0004\b+\u0010\u0003R\u0016\u0010.\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0016\u00101\u001a\u00020/8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0018\u00100R\u0016\u00102\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b$\u0010-R\u001e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030)8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010-R\u0011\u0010:\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b4\u00109¨\u0006;"}, d2 = {"La4/i;", "La4/j;", "<init>", "()V", "", "currentSize", "requiredSize", "b", "(II)I", "Ll30/j0;", "m", "k", "(II)V", "l", "", "f", "()Z", "g", "a", "La4/d;", "operation", "j", "(La4/d;)V", "i", "c", "other", "h", "(La4/i;)V", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "d", "(Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "", "toString", "()Ljava/lang/String;", "", "[La4/d;", "getOpCodes$runtime$annotations", "opCodes", "I", "opCodesSize", "", "[I", "intArgs", "intArgsSize", "", "e", "[Ljava/lang/Object;", "objectArgs", "objectArgsSize", "pushedIntMask", "()I", "size", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public int opCodesSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public int intArgsSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int objectArgsSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int pushedIntMask;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public d[] opCodes = new d[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public int[] intArgs = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public Object[] objectArgs = new Object[16];

    /* JADX INFO: compiled from: Operations.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00072\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, d2 = {"La4/i$a;", "La4/e;", "<init>", "(La4/i;)V", "", "c", "()Z", "", "Landroidx/compose/runtime/changelist/IntParameter;", "parameter", "getInt", "(I)I", "T", "La4/d$t;", "a", "(I)Ljava/lang/Object;", "I", "opIdx", "b", "intIdx", "objIdx", "La4/d;", "()La4/d;", "operation", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int opIdx;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int intIdx;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int objIdx;

        public a() {
        }

        @Override // a4.e
        public <T> T a(int parameter) {
            return (T) i.this.objectArgs[this.objIdx + parameter];
        }

        public final d b() {
            return i.this.opCodes[this.opIdx];
        }

        public final boolean c() {
            if (this.opIdx >= i.this.opCodesSize) {
                return false;
            }
            d dVarB = b();
            this.intIdx += dVarB.getInts();
            this.objIdx += dVarB.getObjects();
            int i11 = this.opIdx + 1;
            this.opIdx = i11;
            return i11 < i.this.opCodesSize;
        }

        @Override // a4.e
        public int getInt(int parameter) {
            return i.this.intArgs[this.intIdx + parameter];
        }
    }

    private final int b(int currentSize, int requiredSize) {
        return k.f(currentSize + k.j(currentSize, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT), requiredSize);
    }

    private final void k(int currentSize, int requiredSize) {
        int[] iArr = new int[b(currentSize, requiredSize)];
        n.l(this.intArgs, iArr, 0, 0, currentSize);
        this.intArgs = iArr;
    }

    private final void l(int currentSize, int requiredSize) {
        Object[] objArr = new Object[b(currentSize, requiredSize)];
        System.arraycopy(this.objectArgs, 0, objArr, 0, currentSize);
        this.objectArgs = objArr;
    }

    private final void m() {
        int iJ = k.j(this.opCodesSize, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        int i11 = this.opCodesSize;
        d[] dVarArr = new d[iJ + i11];
        System.arraycopy(this.opCodes, 0, dVarArr, 0, i11);
        this.opCodes = dVarArr;
    }

    public final void a() {
        this.opCodesSize = 0;
        this.intArgsSize = 0;
        n.y(this.objectArgs, null, 0, this.objectArgsSize);
        this.objectArgsSize = 0;
    }

    public final void c(d operation) {
        int i11 = this.pushedIntMask;
        int ints = operation.getInts();
        if (i11 == ((ints == 0 ? 0 : -1) >>> (32 - ints))) {
            operation.getObjects();
        }
    }

    public final void d(InterfaceC3810d<?> applier, SlotWriter slots, InterfaceC3829f4 rememberManager, f errorContext) {
        if (g()) {
            a aVar = new a();
            while (true) {
                InterfaceC3810d<?> interfaceC3810d = applier;
                SlotWriter slotWriter = slots;
                InterfaceC3829f4 interfaceC3829f4 = rememberManager;
                f fVar = errorContext;
                aVar.b().b(aVar, interfaceC3810d, slotWriter, interfaceC3829f4, fVar);
                if (!aVar.c()) {
                    break;
                }
                applier = interfaceC3810d;
                slots = slotWriter;
                rememberManager = interfaceC3829f4;
                errorContext = fVar;
            }
        }
        a();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getOpCodesSize() {
        return this.opCodesSize;
    }

    public final boolean f() {
        return getOpCodesSize() == 0;
    }

    public final boolean g() {
        return getOpCodesSize() != 0;
    }

    public final void h(i other) {
        d[] dVarArr = this.opCodes;
        int i11 = this.opCodesSize - 1;
        this.opCodesSize = i11;
        d dVar = dVarArr[i11];
        dVarArr[i11] = null;
        other.j(dVar);
        Object[] objArr = this.objectArgs;
        Object[] objArr2 = other.objectArgs;
        int objects = other.objectArgsSize - dVar.getObjects();
        int objects2 = this.objectArgsSize - dVar.getObjects();
        System.arraycopy(objArr, objects2, objArr2, objects, this.objectArgsSize - objects2);
        n.y(this.objectArgs, null, this.objectArgsSize - dVar.getObjects(), this.objectArgsSize);
        n.l(this.intArgs, other.intArgs, other.intArgsSize - dVar.getInts(), this.intArgsSize - dVar.getInts(), this.intArgsSize);
        this.objectArgsSize -= dVar.getObjects();
        this.intArgsSize -= dVar.getInts();
    }

    public final void i(d operation) {
        j(operation);
    }

    public final void j(d operation) {
        if (this.opCodesSize == this.opCodes.length) {
            m();
        }
        int ints = this.intArgsSize + operation.getInts();
        int length = this.intArgs.length;
        if (ints > length) {
            k(length, ints);
        }
        int objects = this.objectArgsSize + operation.getObjects();
        int length2 = this.objectArgs.length;
        if (objects > length2) {
            l(length2, objects);
        }
        d[] dVarArr = this.opCodes;
        int i11 = this.opCodesSize;
        this.opCodesSize = i11 + 1;
        dVarArr[i11] = operation;
        this.intArgsSize += operation.getInts();
        this.objectArgsSize += operation.getObjects();
    }

    @l30.e
    public String toString() {
        return super.toString();
    }

    /* JADX INFO: compiled from: Operations.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0012\u001a\u00020\n\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u000f\u001a\u00028\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\u0011\u001a\u00028\u0001¢\u0006\u0004\b\u0012\u0010\u0013Ja\u0010\u0017\u001a\u00020\n\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\r\"\u0004\b\u0002\u0010\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u000f\u001a\u00028\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\u0011\u001a\u00028\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\u0006\u0010\u0016\u001a\u00028\u0002¢\u0006\u0004\b\u0017\u0010\u0018J}\u0010\u001c\u001a\u00020\n\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\r\"\u0004\b\u0002\u0010\u0014\"\u0004\b\u0003\u0010\u00192\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u000f\u001a\u00028\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00072\u0006\u0010\u0011\u001a\u00028\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u00072\u0006\u0010\u0016\u001a\u00028\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00030\u00072\u0006\u0010\u001b\u001a\u00028\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001e"}, d2 = {"La4/i$b;", "", "La4/i;", "stack", "a", "(La4/i;)La4/i;", "T", "La4/d$t;", "parameter", "value", "Ll30/j0;", "b", "(La4/i;ILjava/lang/Object;)V", "U", "parameter1", "value1", "parameter2", "value2", "c", "(La4/i;ILjava/lang/Object;ILjava/lang/Object;)V", "V", "parameter3", "value3", "e", "(La4/i;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V", "W", "parameter4", "value4", "d", "(La4/i;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class b {
        public static final <T> void b(i iVar, int i11, T t11) {
            iVar.objectArgs[(iVar.objectArgsSize - iVar.opCodes[iVar.opCodesSize - 1].getObjects()) + i11] = t11;
        }

        public static final <T, U> void c(i iVar, int i11, T t11, int i12, U u11) {
            int objects = iVar.objectArgsSize - iVar.opCodes[iVar.opCodesSize - 1].getObjects();
            Object[] objArr = iVar.objectArgs;
            objArr[i11 + objects] = t11;
            objArr[objects + i12] = u11;
        }

        public static final <T, U, V, W> void d(i iVar, int i11, T t11, int i12, U u11, int i13, V v11, int i14, W w11) {
            int objects = iVar.objectArgsSize - iVar.opCodes[iVar.opCodesSize - 1].getObjects();
            Object[] objArr = iVar.objectArgs;
            objArr[i11 + objects] = t11;
            objArr[i12 + objects] = u11;
            objArr[i13 + objects] = v11;
            objArr[objects + i14] = w11;
        }

        public static final <T, U, V> void e(i iVar, int i11, T t11, int i12, U u11, int i13, V v11) {
            int objects = iVar.objectArgsSize - iVar.opCodes[iVar.opCodesSize - 1].getObjects();
            Object[] objArr = iVar.objectArgs;
            objArr[i11 + objects] = t11;
            objArr[i12 + objects] = u11;
            objArr[objects + i13] = v11;
        }

        public static i a(i iVar) {
            return iVar;
        }
    }
}
