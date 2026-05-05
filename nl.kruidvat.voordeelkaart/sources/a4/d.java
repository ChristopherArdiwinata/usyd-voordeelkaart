package a4;

import com.adyen.threeds2.R;
import h4.IntRef;
import java.util.List;
import kotlin.AbstractC3818e0;
import kotlin.C3789a0;
import kotlin.C3796b;
import kotlin.C3804c0;
import kotlin.C3813d2;
import kotlin.C3820e2;
import kotlin.C3843h4;
import kotlin.C3898p3;
import kotlin.C3904q2;
import kotlin.C3906q4;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3811d0;
import kotlin.InterfaceC3829f4;
import kotlin.InterfaceC3912r3;
import kotlin.InterfaceC3944w0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.SlotWriter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:% !\"\u0016#$%&'\u0011()*+,-./0123456789:\u001d;<\u001b\u001e=>\u0014B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u0011\u001a\u00020\u0010*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0016\u001a\u00020\u0010*\u00020\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH$¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0019\u0082\u0001$?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`ab¨\u0006c"}, d2 = {"La4/d;", "", "", "ints", "objects", "<init>", "(II)V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "b", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "Lz3/b;", "c", "(La4/e;Lz3/t4;)Lz3/b;", "a", "", "toString", "()Ljava/lang/String;", "I", "d", "()I", "f", "e", "name", "t", "j0", "h", "b0", "w", "x", "d0", "l", "e0", "i0", "f0", "g0", "n", "m", "y", "r", "j", "c0", "i", "k0", "h0", "z", "s", "p", "q", "o", "u", "a0", "g", "k", "v", "La4/d$a;", "La4/d$b;", "La4/d$c;", "La4/d$d;", "La4/d$e;", "La4/d$f;", "La4/d$g;", "La4/d$h;", "La4/d$i;", "La4/d$j;", "La4/d$k;", "La4/d$l;", "La4/d$m;", "La4/d$n;", "La4/d$o;", "La4/d$p;", "La4/d$q;", "La4/d$r;", "La4/d$s;", "La4/d$u;", "La4/d$v;", "La4/d$w;", "La4/d$x;", "La4/d$y;", "La4/d$z;", "La4/d$a0;", "La4/d$b0;", "La4/d$c0;", "La4/d$d0;", "La4/d$e0;", "La4/d$f0;", "La4/d$g0;", "La4/d$h0;", "La4/d$i0;", "La4/d$j0;", "La4/d$k0;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int ints;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int objects;

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$a;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f598c = new a();

        private a() {
            super(1, 0, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.A(eVar.getInt(0));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$a0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a0 f599c = new a0();

        /* JADX WARN: Illegal instructions before constructor call */
        private a0() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.V0();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$b;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f600c = new b();

        private b() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            C3796b c3796b = (C3796b) eVar.a(t.a(0));
            Object objA = eVar.a(t.a(1));
            if (objA instanceof C3843h4) {
                interfaceC3829f4.e((C3843h4) objA);
            }
            slotWriter.D(c3796b, objA);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$b0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b0 f601c = new b0();

        /* JADX WARN: Illegal instructions before constructor call */
        private b0() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3829f4.b((z30.a) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$c;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f602c = new c();

        private c() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            IntRef intRef = (IntRef) eVar.a(t.a(1));
            int element = intRef != null ? intRef.getElement() : 0;
            a4.a aVar = (a4.a) eVar.a(t.a(0));
            if (element > 0) {
                interfaceC3810d = new C3904q2(interfaceC3810d, element);
            }
            aVar.b(interfaceC3810d, slotWriter, interfaceC3829f4, fVar != null ? a4.h.k(fVar, slotWriter) : null);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$c0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c0 f603c = new c0();

        /* JADX WARN: Illegal instructions before constructor call */
        private c0() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.d1();
        }
    }

    /* JADX INFO: renamed from: a4.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$d;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0001d extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0001d f604c = new C0001d();

        private C0001d() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            int element = ((IntRef) eVar.a(t.a(0))).getElement();
            List list = (List) eVar.a(t.a(1));
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = list.get(i11);
                kotlin.jvm.internal.s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i12 = element + i11;
                interfaceC3810d.f(i12, obj);
                interfaceC3810d.d(i12, obj);
            }
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$d0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d0 f605c = new d0();

        /* JADX WARN: Illegal instructions before constructor call */
        private d0() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3829f4.f((C3898p3) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$e;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f606c = new e();

        private e() {
            super(0, 4, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            C3820e2 c3820e2 = (C3820e2) eVar.a(t.a(2));
            C3820e2 c3820e22 = (C3820e2) eVar.a(t.a(3));
            AbstractC3818e0 abstractC3818e0 = (AbstractC3818e0) eVar.a(t.a(1));
            C3813d2 c3813d2Q = (C3813d2) eVar.a(t.a(0));
            if (c3813d2Q == null && (c3813d2Q = abstractC3818e0.q(c3820e2)) == null) {
                C3804c0.d("Could not resolve state for movable content");
                throw new KotlinNothingValueException();
            }
            List<C3796b> listE0 = slotWriter.E0(1, c3813d2Q.getSlotTable(), 2);
            C3898p3.Companion companion = C3898p3.INSTANCE;
            InterfaceC3944w0 composition = c3820e22.getComposition();
            kotlin.jvm.internal.s.g(composition, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner");
            companion.a(slotWriter, listE0, (InterfaceC3912r3) composition);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$e0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e0 f607c = new e0();

        private e0() {
            super(1, 0, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            int i11 = eVar.getInt(0);
            int parent = slotWriter.getParent();
            int iJ1 = slotWriter.j1(parent);
            int iI1 = slotWriter.i1(parent);
            for (int iMax = Math.max(iJ1, iI1 - i11); iMax < iI1; iMax++) {
                Object obj = slotWriter.slots[slotWriter.Q(iMax)];
                if (obj instanceof C3843h4) {
                    interfaceC3829f4.c((C3843h4) obj);
                } else if (obj instanceof C3898p3) {
                    ((C3898p3) obj).A();
                }
            }
            slotWriter.q1(i11);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$f;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f608c = new f();

        /* JADX WARN: Illegal instructions before constructor call */
        private f() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            C3789a0.t(slotWriter, interfaceC3829f4);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$f0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f0 f609c = new f0();

        private f0() {
            super(1, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            Object objA = eVar.a(t.a(0));
            C3796b c3796b = (C3796b) eVar.a(t.a(1));
            int i11 = eVar.getInt(0);
            if (objA instanceof C3843h4) {
                interfaceC3829f4.e((C3843h4) objA);
            }
            Object objZ0 = slotWriter.Z0(slotWriter.C(c3796b), i11, objA);
            if (objZ0 instanceof C3843h4) {
                interfaceC3829f4.c((C3843h4) objZ0);
            } else if (objZ0 instanceof C3898p3) {
                ((C3898p3) objZ0).A();
            }
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$g;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f610c = new g();

        private g() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            IntRef intRef = (IntRef) eVar.a(t.a(0));
            C3796b c3796b = (C3796b) eVar.a(t.a(1));
            kotlin.jvm.internal.s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            intRef.b(a4.h.i(slotWriter, c3796b, interfaceC3810d));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$g0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g0 f611c = new g0();

        /* JADX WARN: Illegal instructions before constructor call */
        private g0() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.u1(eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$h;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f612c = new h();

        /* JADX WARN: Illegal instructions before constructor call */
        private h() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            kotlin.jvm.internal.s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) eVar.a(t.a(0))) {
                interfaceC3810d.g(obj);
            }
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$h0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h0 f613c = new h0();

        private h0() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3810d.k((z30.p) eVar.a(t.a(1)), eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$i;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f614c = new i();

        private i() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            ((z30.l) eVar.a(t.a(0))).invoke((InterfaceC3811d0) eVar.a(t.a(1)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$i0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i0 f615c = new i0();

        /* JADX WARN: Illegal instructions before constructor call */
        private i0() {
            int i11 = 1;
            super(i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            Object objA = eVar.a(t.a(0));
            int i11 = eVar.getInt(0);
            if (objA instanceof C3843h4) {
                interfaceC3829f4.e((C3843h4) objA);
            }
            Object objZ0 = slotWriter.Z0(slotWriter.getCurrentGroup(), i11, objA);
            if (objZ0 instanceof C3843h4) {
                interfaceC3829f4.c((C3843h4) objZ0);
            } else if (objZ0 instanceof C3898p3) {
                ((C3898p3) objZ0).A();
            }
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$j;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final j f616c = new j();

        /* JADX WARN: Illegal instructions before constructor call */
        private j() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.S();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$j0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final j0 f617c = new j0();

        private j0() {
            super(1, 0, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            int i11 = eVar.getInt(0);
            for (int i12 = 0; i12 < i11; i12++) {
                interfaceC3810d.j();
            }
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$k;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k f618c = new k();

        /* JADX WARN: Illegal instructions before constructor call */
        private k() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            kotlin.jvm.internal.s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            a4.h.j(slotWriter, interfaceC3810d, 0);
            slotWriter.S();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$k0;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k0 extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final k0 f619c = new k0();

        /* JADX WARN: Illegal instructions before constructor call */
        private k0() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3810d.h();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$l;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class l extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final l f620c = new l();

        /* JADX WARN: Illegal instructions before constructor call */
        private l() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3829f4.h((C3898p3) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$m;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class m extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final m f621c = new m();

        /* JADX WARN: Illegal instructions before constructor call */
        private m() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.V((C3796b) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$n;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class n extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final n f622c = new n();

        /* JADX WARN: Illegal instructions before constructor call */
        private n() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.U(0);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\u00020\u0010*\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"La4/d$o;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/t4;", "slots", "Lz3/b;", "c", "(La4/e;Lz3/t4;)Lz3/b;", "Lz3/d;", "applier", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class o extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final o f623c = new o();

        private o() {
            super(1, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            Object objInvoke = ((z30.a) eVar.a(t.a(0))).invoke();
            C3796b c3796b = (C3796b) eVar.a(t.a(1));
            int i11 = eVar.getInt(0);
            kotlin.jvm.internal.s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            slotWriter.z1(c3796b, objInvoke);
            interfaceC3810d.d(i11, objInvoke);
            interfaceC3810d.g(objInvoke);
        }

        @Override // a4.d
        protected C3796b c(a4.e eVar, SlotWriter slotWriter) {
            return (C3796b) eVar.a(t.a(1));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$p;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class p extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p f624c = new p();

        private p() {
            super(0, 2, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            C3906q4 c3906q4 = (C3906q4) eVar.a(t.a(1));
            C3796b c3796b = (C3796b) eVar.a(t.a(0));
            slotWriter.F();
            slotWriter.B0(c3906q4, c3796b.d(c3906q4), false);
            slotWriter.T();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$q;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class q extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final q f625c = new q();

        private q() {
            super(0, 3, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            a4.f fVarK;
            C3906q4 c3906q4 = (C3906q4) eVar.a(t.a(1));
            C3796b c3796b = (C3796b) eVar.a(t.a(0));
            a4.c cVar = (a4.c) eVar.a(t.a(2));
            SlotWriter slotWriterA = c3906q4.A();
            if (fVar != null) {
                try {
                    fVarK = a4.h.k(fVar, slotWriter);
                } catch (Throwable th2) {
                    slotWriterA.K(false);
                    throw th2;
                }
            } else {
                fVarK = null;
            }
            cVar.d(interfaceC3810d, slotWriterA, interfaceC3829f4, fVarK);
            l30.j0 j0Var = l30.j0.f45804a;
            slotWriterA.K(true);
            slotWriter.F();
            slotWriter.B0(c3906q4, c3796b.d(c3906q4), false);
            slotWriter.T();
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$r;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class r extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final r f626c = new r();

        private r() {
            super(1, 0, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            slotWriter.C0(eVar.getInt(0));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$s;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class s extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final s f627c = new s();

        private s() {
            super(3, 0, 2, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3810d.c(eVar.getInt(0), eVar.getInt(1), eVar.getInt(2));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\u00020\u0010*\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"La4/d$u;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/t4;", "slots", "Lz3/b;", "c", "(La4/e;Lz3/t4;)Lz3/b;", "Lz3/d;", "applier", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class u extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final u f628c = new u();

        /* JADX WARN: Illegal instructions before constructor call */
        private u() {
            int i11 = 1;
            super(i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            C3796b c3796b = (C3796b) eVar.a(t.a(0));
            int i11 = eVar.getInt(0);
            interfaceC3810d.j();
            kotlin.jvm.internal.s.g(interfaceC3810d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            interfaceC3810d.f(i11, slotWriter.I0(c3796b));
        }

        @Override // a4.d
        protected C3796b c(a4.e eVar, SlotWriter slotWriter) {
            return (C3796b) eVar.a(t.a(0));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$v;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class v extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final v f629c = new v();

        private v() {
            super(0, 3, 1, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            InterfaceC3944w0 interfaceC3944w0 = (InterfaceC3944w0) eVar.a(t.a(0));
            C3820e2 c3820e2 = (C3820e2) eVar.a(t.a(2));
            ((AbstractC3818e0) eVar.a(t.a(1))).p(c3820e2, C3804c0.e(interfaceC3944w0, c3820e2, slotWriter, null), interfaceC3810d);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$w;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class w extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final w f630c = new w();

        /* JADX WARN: Illegal instructions before constructor call */
        private w() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3829f4.e((C3843h4) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$x;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class x extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final x f631c = new x();

        /* JADX WARN: Illegal instructions before constructor call */
        private x() {
            int i11 = 1;
            super(0, i11, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3829f4.d((C3898p3) eVar.a(t.a(0)));
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$y;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class y extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final y f632c = new y();

        /* JADX WARN: Illegal instructions before constructor call */
        private y() {
            int i11 = 0;
            super(i11, i11, 3, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            C3804c0.n(slotWriter, interfaceC3829f4);
        }
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"La4/d$z;", "La4/d;", "<init>", "()V", "La4/e;", "Lz3/d;", "applier", "Lz3/t4;", "slots", "Lz3/f4;", "rememberManager", "La4/f;", "errorContext", "Ll30/j0;", "a", "(La4/e;Lz3/d;Lz3/t4;Lz3/f4;La4/f;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class z extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final z f633c = new z();

        /* JADX WARN: Illegal instructions before constructor call */
        private z() {
            int i11 = 2;
            super(i11, 0, i11, null);
        }

        @Override // a4.d
        protected void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) {
            interfaceC3810d.b(eVar.getInt(0), eVar.getInt(1));
        }
    }

    public /* synthetic */ d(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12);
    }

    protected abstract void a(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar);

    public final void b(a4.e eVar, InterfaceC3810d<?> interfaceC3810d, SlotWriter slotWriter, InterfaceC3829f4 interfaceC3829f4, a4.f fVar) throws Throwable {
        C3796b c3796bC = c(eVar, slotWriter);
        try {
            a(eVar, interfaceC3810d, slotWriter, interfaceC3829f4, fVar);
        } catch (Throwable th2) {
            throw a4.h.f(th2, fVar, slotWriter, c3796bC);
        }
    }

    protected C3796b c(a4.e eVar, SlotWriter slotWriter) {
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getInts() {
        return this.ints;
    }

    public final String e() {
        String strU = o0.c(getClass()).u();
        return strU == null ? "" : strU;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getObjects() {
        return this.objects;
    }

    public String toString() {
        return e();
    }

    private d(int i11, int i12) {
        this.ints = i11;
        this.objects = i12;
    }

    public /* synthetic */ d(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 0 : i12, null);
    }

    /* JADX INFO: compiled from: Operation.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0007"}, d2 = {"La4/d$t;", "T", "", "", "offset", "a", "(I)I", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class t<T> {
        public static <T> int a(int i11) {
            return i11;
        }
    }
}
