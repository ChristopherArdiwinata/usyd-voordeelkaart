package kotlin;

import androidx.compose.runtime.snapshots.e;
import b4.g;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f2.h1;
import f2.t0;
import f2.u0;
import f2.y0;
import h4.a0;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.InterfaceC3965z0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l4.i0;
import m20.a;
import n4.n;
import n4.t;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: z3.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B'\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u001bJ\u001f\u0010#\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010*\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u00142\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b3\u00104J)\u00108\u001a\u0002072\u0006\u00101\u001a\u0002002\u0006\u00106\u001a\u0002052\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040:H\u0002¢\u0006\u0004\b;\u0010<J\u0011\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b@\u0010\u0013J\u001d\u0010A\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bA\u0010\u0013J\u001d\u0010B\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bD\u0010CJ\u001f\u0010H\u001a\u00020\u00102\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010EH\u0000¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bJ\u0010\u0013J\u000f\u0010K\u001a\u00020\u0010H\u0000¢\u0006\u0004\bK\u0010\u001bJ\u000f\u0010L\u001a\u00020\u0010H\u0016¢\u0006\u0004\bL\u0010\u001bJ\u001d\u0010M\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0016¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0016¢\u0006\u0004\bO\u0010PJ\u001d\u0010R\u001a\u00020\u00102\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\bT\u0010+J\u0017\u0010U\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\bU\u0010+J\u000f\u0010V\u001a\u00020\u0014H\u0016¢\u0006\u0004\bV\u0010\u001dJ+\u0010[\u001a\u00020\u00102\u001a\u0010Z\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020Y\u0012\u0006\u0012\u0004\u0018\u00010Y0X0WH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010_\u001a\u00020\u00102\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0010H\u0016¢\u0006\u0004\ba\u0010\u001bJ\u000f\u0010b\u001a\u00020\u0010H\u0016¢\u0006\u0004\bb\u0010\u001bJ\u000f\u0010c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bc\u0010\u001bJ\u000f\u0010d\u001a\u00020\u0010H\u0016¢\u0006\u0004\bd\u0010\u001bJ\u000f\u0010e\u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u0010\u001bJ5\u0010j\u001a\u00028\u0000\"\u0004\b\u0000\u0010f2\b\u0010g\u001a\u0004\u0018\u00010\u00012\u0006\u0010i\u001a\u00020h2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\bj\u0010kJ\u001b\u0010n\u001a\u0004\u0018\u00010l2\b\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bn\u0010oJ!\u0010p\u001a\u0002072\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\bt\u0010uJ\u001b\u0010w\u001a\u00020\u00102\n\u0010^\u001a\u0006\u0012\u0002\b\u00030vH\u0000¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0010H\u0016¢\u0006\u0004\by\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\bT\u0010z\u001a\u0004\b{\u0010|R\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010}R*\u0010\u0081\u0001\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040~j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u007f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010\u0080\u0001R\u001b\u0010\u0084\u0001\u001a\u00070\u0004j\u0003`\u0082\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010\u0083\u0001R%\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\u000e\n\u0005\bp\u0010\u0087\u0001\u0012\u0005\b\u0088\u0001\u0010\u001bR%\u0010\u008e\u0001\u001a\u00030\u008a\u00018\u0000X\u0080\u0004¢\u0006\u0015\n\u0005\br\u0010\u008b\u0001\u0012\u0005\b\u008d\u0001\u0010\u001b\u001a\u0005\bf\u0010\u008c\u0001R#\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u0002000\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001d\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u0002000\u0092\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u0094\u0001R&\u0010\u0097\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030v0:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010\u0090\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010\u0098\u0001R\u0016\u0010\u0099\u0001\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010\u0098\u0001R\"\u0010\u009a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010\u0090\u0001R$\u0010\u009b\u0001\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b_\u0010\u0090\u0001R-\u0010 \u0001\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u001c\n\u0004\bO\u00103\u0012\u0005\b\u009f\u0001\u0010\u001b\u001a\u0005\b\u009c\u0001\u0010\u001d\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0019\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010¡\u0001R\u001b\u0010¤\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010£\u0001R\u001a\u0010¦\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010¥\u0001R\u0017\u0010§\u0001\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010\u0017R\u001f\u0010¬\u0001\u001a\u00030¨\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bc\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u0017\u0010¯\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010®\u0001R \u0010µ\u0001\u001a\u00030°\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010·\u0001\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010¶\u0001R\u0019\u0010¸\u0001\u001a\u00020\u00148\u0006¢\u0006\r\n\u0004\b'\u00103\u001a\u0005\b¸\u0001\u0010\u001dR\u0016\u0010^\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0017R-\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b)\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0005\b¼\u0001\u0010\u0013R\u0016\u0010¿\u0001\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010\u001dR\u0016\u0010Á\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010\u001dR\u0016\u0010Â\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010\u001dR\u0016\u0010Ä\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010\u001d¨\u0006Å\u0001"}, d2 = {"Lz3/h0;", "Lz3/w0;", "Lz3/j4;", "Lz3/r3;", "", "Lz3/x2;", "Ln4/t;", "Lz3/e0;", "parent", "Lz3/d;", "applier", "Lp30/h;", "recomposeContext", "<init>", "(Lz3/e0;Lz3/d;Lp30/h;)V", "Lkotlin/Function0;", "Ll30/j0;", "content", i.f21753n, "(Lz30/p;)V", "", "reusable", "Lz3/a3;", "I", "(ZLz30/p;)Lz3/a3;", "J", "N", "()V", "G", "()Z", "K", i.f21760u, "M", "value", "forgetConditionalScopes", "C", "(Ljava/lang/Object;Z)V", "", "values", a.f49006c, "(Ljava/util/Set;Z)V", "F", "T", "(Ljava/lang/Object;)V", "La4/a;", "changes", "E", "(La4/a;)V", "Lz3/p3;", "scope", "instance", "Z", "(Lz3/p3;Ljava/lang/Object;)Z", "Lz3/b;", "anchor", "Lz3/q1;", a.f49005b, "(Lz3/p3;Lz3/b;Ljava/lang/Object;)Lz3/q1;", "Lb4/g;", "Y", "()Lf2/t0;", "Ln4/n;", "U", "()Ln4/n;", "z", "i", "q", "(Lz30/p;)Lz3/a3;", "k", "Lf2/h1;", "Lz3/h4;", "ignoreSet", "V", "(Lf2/h1;)V", "v", "a0", "d", "r", "(Ljava/util/Set;)V", "o", "(Ljava/util/Set;)Z", "block", "c", "(Lz30/a;)V", "a", "u", "l", "", "Ll30/s;", "Lz3/e2;", "references", "j", "(Ljava/util/List;)V", "Lz3/d2;", "state", "n", "(Lz3/d2;)V", "s", "b", "y", "x", "A", "R", "to", "", "groupIndex", "m", "(Lz3/w0;ILz30/a;)Ljava/lang/Object;", "Lz3/n4;", "shouldPause", "p", "(Lz3/n4;)Lz3/n4;", "e", "(Lz3/p3;Ljava/lang/Object;)Lz3/q1;", "f", "(Lz3/p3;)V", "X", "(Ljava/lang/Object;Lz3/p3;)V", "Lz3/z0;", "W", "(Lz3/z0;)V", "deactivate", "Lz3/e0;", "getParent", "()Lz3/e0;", "Lz3/d;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingModifications", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "lock", "", "Lz3/g4;", "Ljava/util/Set;", "getAbandonSet$annotations", "abandonSet", "Lz3/q4;", "Lz3/q4;", "()Lz3/q4;", "getSlotTable$runtime$annotations", "slotTable", "g", "Lf2/t0;", "observations", "Lf2/u0;", "h", "Lf2/u0;", "invalidatedScopes", "conditionallyInvalidatedScopes", "derivedStates", "La4/a;", "lateChanges", "observationsProcessed", "invalidations", "getPendingInvalidScopes$runtime", "setPendingInvalidScopes$runtime", "(Z)V", "getPendingInvalidScopes$runtime$annotations", "pendingInvalidScopes", "Lz3/n4;", "Lz3/b3;", "Lz3/b3;", "pendingPausedComposition", "Lz3/h0;", "invalidationDelegate", "invalidationDelegateGroup", "Lz3/q0;", "Lz3/q0;", "Q", "()Lz3/q0;", "observerHolder", "Lh4/t;", "Lh4/t;", "rememberManager", "Lz3/x;", "B", "Lz3/x;", i.f21752m, "()Lz3/x;", "composer", "Lp30/h;", "_recomposeContext", "isRoot", "Lz30/p;", "getComposable", "()Lz30/p;", "setComposable", "composable", "O", "areChildrenComposing", "t", "isComposing", "isDisposed", "w", "hasInvalidations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3839h0 implements InterfaceC3944w0, InterfaceC3857j4, InterfaceC3912r3, InterfaceC3953x2, t {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final h4.t rememberManager;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final C3950x composer;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final h _recomposeContext;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final boolean isRoot;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private p<? super InterfaceC3901q, ? super Integer, j0> composable;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3818e0 parent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3810d<?> applier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> pendingModifications;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<InterfaceC3836g4> abandonSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 slotTable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> observations;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final u0<C3898p3> invalidatedScopes;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final u0<C3898p3> conditionallyInvalidatedScopes;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> derivedStates;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final a4.a changes;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final a4.a lateChanges;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> observationsProcessed;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private t0<Object, Object> invalidations;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean pendingInvalidScopes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3885n4 shouldPause;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private C3800b3 pendingPausedComposition;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private C3839h0 invalidationDelegate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int invalidationDelegateGroup;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final C3902q0 observerHolder;

    public C3839h0(AbstractC3818e0 abstractC3818e0, InterfaceC3810d<?> interfaceC3810d, h hVar) {
        this.parent = abstractC3818e0;
        this.applier = interfaceC3810d;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.pendingModifications = new AtomicReference<>(null);
        this.lock = new Object();
        int i11 = 0;
        int i12 = 1;
        Set<InterfaceC3836g4> setL = new u0(i11, i12, defaultConstructorMarker).l();
        this.abandonSet = setL;
        C3906q4 c3906q4 = new C3906q4();
        if (abstractC3818e0.e()) {
            c3906q4.g();
        }
        if (abstractC3818e0.getCollectingSourceInformation()) {
            c3906q4.h();
        }
        this.slotTable = c3906q4;
        this.observations = g.d(null, 1, null);
        this.invalidatedScopes = new u0<>(i11, i12, defaultConstructorMarker);
        this.conditionallyInvalidatedScopes = new u0<>(i11, i12, defaultConstructorMarker);
        this.derivedStates = g.d(null, 1, null);
        a4.a aVar = new a4.a();
        this.changes = aVar;
        a4.a aVar2 = new a4.a();
        this.lateChanges = aVar2;
        this.observationsProcessed = g.d(null, 1, null);
        this.invalidations = g.d(null, 1, null);
        C3902q0 c3902q0 = new C3902q0(null, false, abstractC3818e0, 3, null);
        this.observerHolder = c3902q0;
        this.rememberManager = new h4.t();
        C3950x c3950x = new C3950x(interfaceC3810d, abstractC3818e0, c3906q4, setL, aVar, aVar2, c3902q0, this);
        abstractC3818e0.t(c3950x);
        this.composer = c3950x;
        this._recomposeContext = hVar;
        this.isRoot = abstractC3818e0 instanceof C3968z3;
        this.composable = C3866l.f91590a.d();
    }

    private final void C(Object value, boolean forgetConditionalScopes) {
        Object objE = this.observations.e(value);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof u0)) {
            C3898p3 c3898p3 = (C3898p3) objE;
            if (g.g(this.observationsProcessed, value, c3898p3) || c3898p3.v(value) == EnumC3903q1.IGNORED) {
                return;
            }
            if (!c3898p3.w() || forgetConditionalScopes) {
                this.invalidatedScopes.h(c3898p3);
                return;
            } else {
                this.conditionallyInvalidatedScopes.h(c3898p3);
                return;
            }
        }
        u0 u0Var = (u0) objE;
        Object[] objArr = u0Var.elements;
        long[] jArr = u0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C3898p3 c3898p32 = (C3898p3) objArr[(i11 << 3) + i13];
                        if (!g.g(this.observationsProcessed, value, c3898p32) && c3898p32.v(value) != EnumC3903q1.IGNORED) {
                            if (!c3898p32.w() || forgetConditionalScopes) {
                                this.invalidatedScopes.h(c3898p32);
                            } else {
                                this.conditionallyInvalidatedScopes.h(c3898p32);
                            }
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void D(java.util.Set<? extends java.lang.Object> r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3839h0.D(java.util.Set, boolean):void");
    }

    /* JADX WARN: Finally extract failed */
    private final void E(a4.a changes) {
        InterfaceC3810d<?> interfaceC3810dD;
        h4.t tVarE;
        long[] jArr;
        long[] jArr2;
        long j11;
        char c11;
        long j12;
        int i11;
        boolean zD;
        long[] jArr3;
        this.rememberManager.r(this.abandonSet, this.composer.N0());
        try {
            if (changes.c()) {
                try {
                    if (this.lateChanges.c() && this.pendingPausedComposition == null) {
                        this.rememberManager.j();
                    }
                } finally {
                }
            } else {
                C3800b3 c3800b3 = this.pendingPausedComposition;
                if (c3800b3 == null || (interfaceC3810dD = c3800b3.d()) == null) {
                    interfaceC3810dD = this.applier;
                }
                C3800b3 c3800b32 = this.pendingPausedComposition;
                String str = s.e(interfaceC3810dD, c3800b32 != null ? c3800b32.d() : null) ? "Compose:recordChanges" : "Compose:applyChanges";
                a0 a0Var = a0.f34257a;
                Object objA = a0Var.a(str);
                try {
                    C3800b3 c3800b33 = this.pendingPausedComposition;
                    if (c3800b33 == null || (tVarE = c3800b33.getRememberManager()) == null) {
                        tVarE = this.rememberManager;
                    }
                    interfaceC3810dD.i();
                    SlotWriter slotWriterA = this.slotTable.A();
                    int i12 = 0;
                    try {
                        changes.b(interfaceC3810dD, slotWriterA, tVarE, this.composer.N0());
                        j0 j0Var = j0.f45804a;
                        slotWriterA.K(true);
                        interfaceC3810dD.e();
                        a0Var.b(objA);
                        this.rememberManager.m();
                        this.rememberManager.n();
                        if (this.pendingInvalidScopes) {
                            objA = a0Var.a("Compose:unobserve");
                            try {
                                this.pendingInvalidScopes = false;
                                t0<Object, Object> t0Var = this.observations;
                                long[] jArr4 = t0Var.metadata;
                                int length = jArr4.length - 2;
                                if (length >= 0) {
                                    int i13 = 0;
                                    while (true) {
                                        long j13 = jArr4[i13];
                                        char c12 = 7;
                                        long j14 = -9187201950435737472L;
                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i14 = 8;
                                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                                            int i16 = i12;
                                            while (i16 < i15) {
                                                if ((j13 & 255) < 128) {
                                                    int i17 = (i13 << 3) + i16;
                                                    c11 = c12;
                                                    Object obj = t0Var.keys[i17];
                                                    Object obj2 = t0Var.values[i17];
                                                    j12 = j14;
                                                    if (obj2 instanceof u0) {
                                                        s.g(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                        u0 u0Var = (u0) obj2;
                                                        Object[] objArr = u0Var.elements;
                                                        long[] jArr5 = u0Var.metadata;
                                                        int length2 = jArr5.length - 2;
                                                        if (length2 >= 0) {
                                                            j11 = j13;
                                                            int i18 = i14;
                                                            int i19 = 0;
                                                            while (true) {
                                                                long j15 = jArr5[i19];
                                                                Object[] objArr2 = objArr;
                                                                long[] jArr6 = jArr5;
                                                                if ((((~j15) << c11) & j15 & j12) != j12) {
                                                                    int i21 = 8 - ((~(i19 - length2)) >>> 31);
                                                                    int i22 = 0;
                                                                    while (i22 < i21) {
                                                                        if ((j15 & 255) < 128) {
                                                                            jArr3 = jArr4;
                                                                            int i23 = (i19 << 3) + i22;
                                                                            if (!((C3898p3) objArr2[i23]).u()) {
                                                                                u0Var.A(i23);
                                                                            }
                                                                        } else {
                                                                            jArr3 = jArr4;
                                                                        }
                                                                        j15 >>= i18;
                                                                        i22++;
                                                                        jArr4 = jArr3;
                                                                    }
                                                                    jArr2 = jArr4;
                                                                    if (i21 != i18) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr2 = jArr4;
                                                                }
                                                                if (i19 == length2) {
                                                                    break;
                                                                }
                                                                i19++;
                                                                objArr = objArr2;
                                                                jArr5 = jArr6;
                                                                jArr4 = jArr2;
                                                                i18 = 8;
                                                            }
                                                        } else {
                                                            jArr2 = jArr4;
                                                            j11 = j13;
                                                        }
                                                        zD = u0Var.d();
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j11 = j13;
                                                        s.g(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                        zD = !((C3898p3) obj2).u();
                                                    }
                                                    if (zD) {
                                                        t0Var.v(i17);
                                                    }
                                                    i11 = 8;
                                                } else {
                                                    jArr2 = jArr4;
                                                    j11 = j13;
                                                    c11 = c12;
                                                    j12 = j14;
                                                    i11 = i14;
                                                }
                                                j13 = j11 >> i11;
                                                i16++;
                                                i14 = i11;
                                                c12 = c11;
                                                j14 = j12;
                                                jArr4 = jArr2;
                                            }
                                            jArr = jArr4;
                                            if (i15 != i14) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr4;
                                        }
                                        if (i13 == length) {
                                            break;
                                        }
                                        i13++;
                                        jArr4 = jArr;
                                        i12 = 0;
                                    }
                                }
                                F();
                                j0 j0Var2 = j0.f45804a;
                                a0.f34257a.b(objA);
                            } finally {
                                a0.f34257a.b(objA);
                            }
                        }
                        try {
                            if (this.lateChanges.c() && this.pendingPausedComposition == null) {
                                this.rememberManager.j();
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        slotWriterA.K(false);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (this.lateChanges.c() && this.pendingPausedComposition == null) {
                    this.rememberManager.j();
                }
                throw th4;
            } finally {
            }
        }
    }

    private final void F() {
        char c11;
        long j11;
        long j12;
        long j13;
        long[] jArr;
        long[] jArr2;
        long j14;
        int i11;
        char c12;
        long j15;
        long j16;
        int i12;
        boolean zD;
        long[] jArr3;
        int i13;
        int i14;
        t0<Object, Object> t0Var = this.derivedStates;
        long[] jArr4 = t0Var.metadata;
        int length = jArr4.length - 2;
        char c13 = 7;
        long j17 = -9187201950435737472L;
        int i15 = 8;
        if (length >= 0) {
            int i16 = 0;
            long j18 = 128;
            while (true) {
                long j19 = jArr4[i16];
                j12 = 255;
                if ((((~j19) << c13) & j19 & j17) != j17) {
                    int i17 = 8 - ((~(i16 - length)) >>> 31);
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j19 & 255) < j18) {
                            c12 = c13;
                            int i19 = (i16 << 3) + i18;
                            j15 = j17;
                            Object obj = t0Var.keys[i19];
                            Object obj2 = t0Var.values[i19];
                            if (obj2 instanceof u0) {
                                s.g(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                u0 u0Var = (u0) obj2;
                                Object[] objArr = u0Var.elements;
                                long[] jArr5 = u0Var.metadata;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j16 = j18;
                                    int i21 = 0;
                                    int i22 = i15;
                                    while (true) {
                                        int i23 = length2;
                                        long j21 = jArr5[i21];
                                        j14 = j19;
                                        if ((((~j21) << c12) & j21 & j15) != j15) {
                                            int i24 = 8 - ((~(i21 - i23)) >>> 31);
                                            int i25 = 0;
                                            while (i25 < i24) {
                                                if ((j21 & 255) < j16) {
                                                    jArr3 = jArr4;
                                                    int i26 = (i21 << 3) + i25;
                                                    i13 = i25;
                                                    i14 = i18;
                                                    if (!g.e(this.observations, (InterfaceC3965z0) objArr[i26])) {
                                                        u0Var.A(i26);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i13 = i25;
                                                    i14 = i18;
                                                }
                                                j21 >>= i22;
                                                i25 = i13 + 1;
                                                i18 = i14;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i11 = i18;
                                            if (i24 != i22) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i11 = i18;
                                        }
                                        length2 = i23;
                                        if (i21 == length2) {
                                            break;
                                        }
                                        i21++;
                                        j19 = j14;
                                        i18 = i11;
                                        jArr4 = jArr2;
                                        i22 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j14 = j19;
                                    i11 = i18;
                                    j16 = j18;
                                }
                                zD = u0Var.d();
                            } else {
                                jArr2 = jArr4;
                                j14 = j19;
                                i11 = i18;
                                j16 = j18;
                                s.g(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zD = !g.e(this.observations, (InterfaceC3965z0) obj2);
                            }
                            if (zD) {
                                t0Var.v(i19);
                            }
                            i12 = 8;
                        } else {
                            jArr2 = jArr4;
                            j14 = j19;
                            i11 = i18;
                            c12 = c13;
                            j15 = j17;
                            j16 = j18;
                            i12 = i15;
                        }
                        j19 = j14 >> i12;
                        i18 = i11 + 1;
                        i15 = i12;
                        c13 = c12;
                        j17 = j15;
                        j18 = j16;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c11 = c13;
                    j11 = j17;
                    j13 = j18;
                    if (i17 != i15) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c11 = c13;
                    j11 = j17;
                    j13 = j18;
                }
                if (i16 == length) {
                    break;
                }
                i16++;
                c13 = c11;
                j17 = j11;
                j18 = j13;
                jArr4 = jArr;
                i15 = 8;
            }
        } else {
            c11 = 7;
            j11 = -9187201950435737472L;
            j12 = 255;
            j13 = 128;
        }
        if (!this.conditionallyInvalidatedScopes.e()) {
            return;
        }
        u0<C3898p3> u0Var2 = this.conditionallyInvalidatedScopes;
        Object[] objArr2 = u0Var2.elements;
        long[] jArr6 = u0Var2.metadata;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i27 = 0;
        while (true) {
            long j22 = jArr6[i27];
            if ((((~j22) << c11) & j22 & j11) != j11) {
                int i28 = 8 - ((~(i27 - length3)) >>> 31);
                for (int i29 = 0; i29 < i28; i29++) {
                    if ((j22 & j12) < j13) {
                        int i31 = (i27 << 3) + i29;
                        if (!((C3898p3) objArr2[i31]).w()) {
                            u0Var2.A(i31);
                        }
                    }
                    j22 >>= 8;
                }
                if (i28 != 8) {
                    return;
                }
            }
            if (i27 == length3) {
                return;
            } else {
                i27++;
            }
        }
    }

    private final boolean G() {
        boolean z11;
        synchronized (this.lock) {
            z11 = true;
            if (this.state != 1) {
                z11 = false;
            }
            if (z11) {
                this.state = 0;
            }
        }
        return z11;
    }

    private final void H(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        this.composable = content;
        this.parent.a(this, content);
    }

    private final InterfaceC3792a3 I(boolean reusable, p<? super InterfaceC3901q, ? super Integer, j0> content) {
        if (!(this.pendingPausedComposition == null)) {
            C3828f3.b("A pausable composition is in progress");
        }
        C3800b3 c3800b3 = new C3800b3(this, this.parent, this.composer, this.abandonSet, content, reusable, this.applier, this.lock);
        this.pendingPausedComposition = c3800b3;
        return c3800b3;
    }

    private final void J(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        this.composer.G1();
        H(content);
        this.composer.A0();
    }

    private final void K() {
        Object andSet = this.pendingModifications.getAndSet(C3846i0.f91535a);
        if (andSet != null) {
            if (s.e(andSet, C3846i0.f91535a)) {
                C3804c0.d("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                D((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C3804c0.d("corrupt pendingModifications drain: " + this.pendingModifications);
                throw new KotlinNothingValueException();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                D(set, true);
            }
        }
    }

    private final void L() {
        Object andSet = this.pendingModifications.getAndSet(null);
        if (s.e(andSet, C3846i0.f91535a)) {
            return;
        }
        if (andSet instanceof Set) {
            D((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                D(set, false);
            }
            return;
        }
        if (andSet != null) {
            C3804c0.d("corrupt pendingModifications drain: " + this.pendingModifications);
            throw new KotlinNothingValueException();
        }
        if (this.pendingPausedComposition == null) {
            C3804c0.c("calling recordModificationsOf and applyChanges concurrently is not supported");
        }
    }

    private final void M() {
        Object andSet = this.pendingModifications.getAndSet(a1.d());
        if (s.e(andSet, C3846i0.f91535a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            D((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            C3804c0.d("corrupt pendingModifications drain: " + this.pendingModifications);
            throw new KotlinNothingValueException();
        }
        for (Set<? extends Object> set : (Set[]) andSet) {
            D(set, false);
        }
    }

    private final void N() {
        int i11 = this.state;
        if (!(i11 == 0)) {
            C3828f3.b(i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.pendingPausedComposition == null) {
            return;
        }
        C3828f3.b("A pausable composition is in progress");
    }

    private final boolean O() {
        return this.composer.J0();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[Catch: all -> 0x001e, EDGE_INSN: B:64:0x00a6->B:49:0x00a6 BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], EDGE_INSN: B:65:0x00a6->B:49:0x00a6 BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.EnumC3903q1 S(kotlin.C3898p3 r21, kotlin.C3796b r22, java.lang.Object r23) {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r22
            r3 = r23
            java.lang.Object r4 = r1.lock
            monitor-enter(r4)
            z3.h0 r5 = r1.invalidationDelegate     // Catch: java.lang.Throwable -> L1e
            r6 = 0
            if (r5 == 0) goto L21
            z3.q4 r7 = r1.slotTable     // Catch: java.lang.Throwable -> L1e
            int r8 = r1.invalidationDelegateGroup     // Catch: java.lang.Throwable -> L1e
            boolean r7 = r7.w(r8, r2)     // Catch: java.lang.Throwable -> L1e
            if (r7 == 0) goto L1b
            goto L1c
        L1b:
            r5 = r6
        L1c:
            r6 = r5
            goto L21
        L1e:
            r0 = move-exception
            goto Lc4
        L21:
            if (r6 != 0) goto Lab
            boolean r5 = r1.Z(r0, r3)     // Catch: java.lang.Throwable -> L1e
            if (r5 == 0) goto L2d
            z3.q1 r0 = kotlin.EnumC3903q1.IMMINENT     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r4)
            return r0
        L2d:
            if (r3 != 0) goto L38
            f2.t0<java.lang.Object, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> L1e
            z3.l4 r7 = kotlin.C3871l4.f91602a     // Catch: java.lang.Throwable -> L1e
            b4.g.i(r5, r0, r7)     // Catch: java.lang.Throwable -> L1e
            goto Lab
        L38:
            boolean r5 = r3 instanceof kotlin.InterfaceC3965z0     // Catch: java.lang.Throwable -> L1e
            if (r5 != 0) goto L45
            f2.t0<java.lang.Object, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> L1e
            z3.l4 r7 = kotlin.C3871l4.f91602a     // Catch: java.lang.Throwable -> L1e
            b4.g.i(r5, r0, r7)     // Catch: java.lang.Throwable -> L1e
            goto Lab
        L45:
            f2.t0<java.lang.Object, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r5 = r5.e(r0)     // Catch: java.lang.Throwable -> L1e
            if (r5 == 0) goto La6
            boolean r7 = r5 instanceof f2.u0     // Catch: java.lang.Throwable -> L1e
            if (r7 == 0) goto La1
            f2.u0 r5 = (f2.u0) r5     // Catch: java.lang.Throwable -> L1e
            java.lang.Object[] r7 = r5.elements     // Catch: java.lang.Throwable -> L1e
            long[] r5 = r5.metadata     // Catch: java.lang.Throwable -> L1e
            int r8 = r5.length     // Catch: java.lang.Throwable -> L1e
            int r8 = r8 + (-2)
            if (r8 < 0) goto La6
            r10 = 0
        L5d:
            r11 = r5[r10]     // Catch: java.lang.Throwable -> L1e
            long r13 = ~r11     // Catch: java.lang.Throwable -> L1e
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13     // Catch: java.lang.Throwable -> L1e
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L77:
            if (r15 >= r13) goto L99
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L90
            int r16 = r10 << 3
            int r16 = r16 + r15
            r9 = r7[r16]     // Catch: java.lang.Throwable -> L1e
            r16 = r14
            z3.l4 r14 = kotlin.C3871l4.f91602a     // Catch: java.lang.Throwable -> L1e
            if (r9 != r14) goto L92
            goto Lab
        L90:
            r16 = r14
        L92:
            long r11 = r11 >> r16
            int r15 = r15 + 1
            r14 = r16
            goto L77
        L99:
            r9 = r14
            if (r13 != r9) goto La6
        L9c:
            if (r10 == r8) goto La6
            int r10 = r10 + 1
            goto L5d
        La1:
            z3.l4 r7 = kotlin.C3871l4.f91602a     // Catch: java.lang.Throwable -> L1e
            if (r5 != r7) goto La6
            goto Lab
        La6:
            f2.t0<java.lang.Object, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> L1e
            b4.g.a(r5, r0, r3)     // Catch: java.lang.Throwable -> L1e
        Lab:
            monitor-exit(r4)
            if (r6 == 0) goto Lb3
            z3.q1 r0 = r6.S(r0, r2, r3)
            return r0
        Lb3:
            z3.e0 r0 = r1.parent
            r0.o(r1)
            boolean r0 = r1.t()
            if (r0 == 0) goto Lc1
            z3.q1 r0 = kotlin.EnumC3903q1.DEFERRED
            return r0
        Lc1:
            z3.q1 r0 = kotlin.EnumC3903q1.SCHEDULED
            return r0
        Lc4:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3839h0.S(z3.p3, z3.b, java.lang.Object):z3.q1");
    }

    private final void T(Object value) {
        Object objE = this.observations.e(value);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof u0)) {
            C3898p3 c3898p3 = (C3898p3) objE;
            if (c3898p3.v(value) == EnumC3903q1.IMMINENT) {
                g.a(this.observationsProcessed, value, c3898p3);
                return;
            }
            return;
        }
        u0 u0Var = (u0) objE;
        Object[] objArr = u0Var.elements;
        long[] jArr = u0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j11) < 128) {
                        C3898p3 c3898p32 = (C3898p3) objArr[(i11 << 3) + i13];
                        if (c3898p32.v(value) == EnumC3903q1.IMMINENT) {
                            g.a(this.observationsProcessed, value, c3898p32);
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final n U() {
        this.observerHolder.a();
        return null;
    }

    private final t0<Object, Object> Y() {
        t0<Object, Object> t0Var = this.invalidations;
        this.invalidations = g.d(null, 1, null);
        return t0Var;
    }

    private final boolean Z(C3898p3 scope, Object instance) {
        return t() && this.composer.I1(scope, instance);
    }

    @Override // kotlin.InterfaceC3944w0
    public void A() {
        synchronized (this.lock) {
            try {
                for (Object obj : this.slotTable.getSlots()) {
                    C3898p3 c3898p3 = obj instanceof C3898p3 ? (C3898p3) obj : null;
                    if (c3898p3 != null) {
                        c3898p3.invalidate();
                    }
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final C3950x getComposer() {
        return this.composer;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final C3902q0 getObserverHolder() {
        return this.observerHolder;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final C3906q4 getSlotTable() {
        return this.slotTable;
    }

    public final void V(h1<C3843h4> ignoreSet) {
        this.pendingPausedComposition = null;
        if (ignoreSet != null) {
            this.rememberManager.q(ignoreSet);
            this.state = 2;
        }
    }

    public final void W(InterfaceC3965z0<?> state) {
        if (g.e(this.observations, state)) {
            return;
        }
        g.h(this.derivedStates, state);
    }

    public final void X(Object instance, C3898p3 scope) {
        g.g(this.observations, instance, scope);
    }

    @Override // kotlin.InterfaceC3944w0, kotlin.InterfaceC3912r3
    public void a(Object value) {
        C3898p3 c3898p3L0;
        int i11;
        int i12;
        int i13;
        if (O() || (c3898p3L0 = this.composer.L0()) == null) {
            return;
        }
        int i14 = 1;
        c3898p3L0.O(true);
        boolean z11 = c3898p3L0.z(value);
        U();
        if (z11) {
            return;
        }
        if (value instanceof l4.j0) {
            ((l4.j0) value).b0(e.a(1));
        }
        g.a(this.observations, value, c3898p3L0);
        if (value instanceof InterfaceC3965z0) {
            InterfaceC3965z0<?> interfaceC3965z0 = (InterfaceC3965z0) value;
            InterfaceC3965z0.a<?> aVarA0 = interfaceC3965z0.a0();
            g.h(this.derivedStates, value);
            y0<i0> y0VarB = aVarA0.b();
            Object[] objArr = y0VarB.keys;
            long[] jArr = y0VarB.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr[i15];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8;
                        int i17 = 8 - ((~(i15 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if ((j11 & 255) < 128) {
                                i12 = i14;
                                i0 i0Var = (i0) objArr[(i15 << 3) + i18];
                                if (i0Var instanceof l4.j0) {
                                    i13 = i16;
                                    ((l4.j0) i0Var).b0(e.a(i12));
                                } else {
                                    i13 = i16;
                                }
                                g.a(this.derivedStates, i0Var, value);
                            } else {
                                i12 = i14;
                                i13 = i16;
                            }
                            j11 >>= i13;
                            i18++;
                            i14 = i12;
                            i16 = i13;
                        }
                        i11 = i14;
                        if (i17 != i16) {
                            break;
                        }
                    } else {
                        i11 = i14;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    i14 = i11;
                }
            }
            c3898p3L0.y(interfaceC3965z0, aVarA0.a());
        }
    }

    public final void a0() {
        synchronized (this.lock) {
            M();
            t0<Object, Object> t0VarY = Y();
            try {
                this.composer.K1(t0VarY);
                j0 j0Var = j0.f45804a;
            } finally {
            }
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public void b() {
        synchronized (this.lock) {
            try {
                if (this.lateChanges.d()) {
                    E(this.lateChanges);
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        h4.t tVar = this.rememberManager;
                        try {
                            tVar.r(this.abandonSet, this.composer.N0());
                            tVar.j();
                            tVar.i();
                        } catch (Throwable th3) {
                            tVar.i();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    x();
                    throw th4;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public void c(z30.a<j0> block) {
        this.composer.f1(block);
    }

    @Override // kotlin.InterfaceC3811d0
    public void d() {
        synchronized (this.lock) {
            try {
                if (this.composer.getIsComposing()) {
                    C3828f3.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.state != 3) {
                    this.state = 3;
                    this.composable = C3866l.f91590a.c();
                    a4.a aVarM0 = this.composer.getDeferredChanges();
                    if (aVarM0 != null) {
                        E(aVarM0);
                    }
                    boolean z11 = this.slotTable.getGroupsSize() > 0;
                    if (z11 || !this.abandonSet.isEmpty()) {
                        h4.t tVar = this.rememberManager;
                        try {
                            tVar.r(this.abandonSet, this.composer.N0());
                            if (z11) {
                                this.applier.i();
                                SlotWriter slotWriterA = this.slotTable.A();
                                try {
                                    C3804c0.n(slotWriterA, this.rememberManager);
                                    j0 j0Var = j0.f45804a;
                                    slotWriterA.K(true);
                                    this.applier.clear();
                                    this.applier.e();
                                    tVar.m();
                                } catch (Throwable th2) {
                                    slotWriterA.K(false);
                                    throw th2;
                                }
                            }
                            tVar.j();
                            tVar.i();
                        } catch (Throwable th3) {
                            tVar.i();
                            throw th3;
                        }
                    }
                    this.composer.u0();
                }
                j0 j0Var2 = j0.f45804a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.parent.z(this);
    }

    @Override // kotlin.InterfaceC3857j4
    public void deactivate() {
        synchronized (this.lock) {
            try {
                if (!(this.pendingPausedComposition == null)) {
                    C3828f3.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z11 = this.slotTable.getGroupsSize() > 0;
                if (z11 || !this.abandonSet.isEmpty()) {
                    a0 a0Var = a0.f34257a;
                    Object objA = a0Var.a("Compose:deactivate");
                    try {
                        h4.t tVar = this.rememberManager;
                        try {
                            tVar.r(this.abandonSet, this.composer.N0());
                            if (z11) {
                                this.applier.i();
                                SlotWriter slotWriterA = this.slotTable.A();
                                try {
                                    C3789a0.t(slotWriterA, this.rememberManager);
                                    j0 j0Var = j0.f45804a;
                                    slotWriterA.K(true);
                                    this.applier.e();
                                    tVar.m();
                                } catch (Throwable th2) {
                                    slotWriterA.K(false);
                                    throw th2;
                                }
                            }
                            tVar.j();
                            tVar.i();
                            j0 j0Var2 = j0.f45804a;
                            a0Var.b(objA);
                        } catch (Throwable th3) {
                            tVar.i();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        a0.f34257a.b(objA);
                        throw th4;
                    }
                }
                g.b(this.observations);
                g.b(this.derivedStates);
                g.b(this.invalidations);
                this.changes.a();
                this.lateChanges.a();
                this.composer.t0();
                this.state = 1;
                j0 j0Var3 = j0.f45804a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @Override // kotlin.InterfaceC3912r3
    public EnumC3903q1 e(C3898p3 scope, Object instance) {
        C3839h0 c3839h0;
        if (scope.j()) {
            scope.F(true);
        }
        C3796b anchor = scope.getAnchor();
        if (anchor == null || !anchor.b()) {
            return EnumC3903q1.IGNORED;
        }
        if (!this.slotTable.B(anchor)) {
            synchronized (this.lock) {
                c3839h0 = this.invalidationDelegate;
            }
            return (c3839h0 == null || !c3839h0.Z(scope, instance)) ? EnumC3903q1.IGNORED : EnumC3903q1.IMMINENT;
        }
        if (!scope.i()) {
            return EnumC3903q1.IGNORED;
        }
        EnumC3903q1 enumC3903q1S = S(scope, anchor, instance);
        if (enumC3903q1S != EnumC3903q1.IGNORED) {
            U();
        }
        return enumC3903q1S;
    }

    @Override // kotlin.InterfaceC3912r3
    public void f(C3898p3 scope) {
        this.pendingInvalidScopes = true;
        U();
    }

    @Override // kotlin.InterfaceC3811d0
    public boolean h() {
        return this.state == 3;
    }

    @Override // kotlin.InterfaceC3857j4
    public void i(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        G();
        N();
        J(content);
    }

    @Override // kotlin.InterfaceC3944w0
    public void j(List<l30.s<C3820e2, C3820e2>> references) {
        int size = references.size();
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z11 = true;
                break;
            } else if (!s.e(references.get(i11).c().getComposition(), this)) {
                break;
            } else {
                i11++;
            }
        }
        if (!z11) {
            C3804c0.c("Check failed");
        }
        try {
            this.composer.U0(references);
            j0 j0Var = j0.f45804a;
        } catch (Throwable th2) {
            try {
                if (!this.abandonSet.isEmpty()) {
                    h4.t tVar = this.rememberManager;
                    try {
                        tVar.r(this.abandonSet, this.composer.N0());
                        tVar.j();
                        tVar.i();
                    } catch (Throwable th3) {
                        tVar.i();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                x();
                throw th4;
            }
        }
    }

    @Override // kotlin.InterfaceC3953x2
    public InterfaceC3792a3 k(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        G();
        N();
        return I(true, content);
    }

    @Override // kotlin.InterfaceC3944w0
    public boolean l() {
        synchronized (this.lock) {
            C3800b3 c3800b3 = this.pendingPausedComposition;
            if (c3800b3 != null && !c3800b3.f()) {
                c3800b3.h();
                c3800b3.d().l();
                return false;
            }
            K();
            try {
                try {
                    boolean zH1 = this.composer.h1(Y(), this.shouldPause);
                    if (!zH1) {
                        L();
                    }
                    return zH1;
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        h4.t tVar = this.rememberManager;
                        try {
                            tVar.r(this.abandonSet, this.composer.N0());
                            tVar.j();
                            tVar.i();
                        } catch (Throwable th3) {
                            tVar.i();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    x();
                    throw th4;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public <R> R m(InterfaceC3944w0 to2, int groupIndex, z30.a<? extends R> block) {
        if (to2 == null || s.e(to2, this) || groupIndex < 0) {
            return block.invoke();
        }
        this.invalidationDelegate = (C3839h0) to2;
        this.invalidationDelegateGroup = groupIndex;
        try {
            return block.invoke();
        } finally {
            this.invalidationDelegate = null;
            this.invalidationDelegateGroup = 0;
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public void n(C3813d2 state) {
        h4.t tVar = this.rememberManager;
        try {
            tVar.r(this.abandonSet, this.composer.N0());
            SlotWriter slotWriterA = state.getSlotTable().A();
            try {
                C3804c0.n(slotWriterA, this.rememberManager);
                j0 j0Var = j0.f45804a;
                slotWriterA.K(true);
                tVar.m();
            } catch (Throwable th2) {
                slotWriterA.K(false);
                throw th2;
            }
        } finally {
            tVar.i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // kotlin.InterfaceC3944w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean o(java.util.Set<? extends java.lang.Object> r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof b4.e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5c
            b4.e r15 = (b4.e) r15
            f2.h1 r15 = r15.b()
            java.lang.Object[] r0 = r15.elements
            long[] r15 = r15.metadata
            int r3 = r15.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L7d
            r4 = r1
        L16:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L30:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            f2.t0<java.lang.Object, java.lang.Object> r11 = r14.observations
            boolean r11 = b4.g.e(r11, r10)
            if (r11 != 0) goto L50
            f2.t0<java.lang.Object, java.lang.Object> r11 = r14.derivedStates
            boolean r10 = b4.g.e(r11, r10)
            if (r10 == 0) goto L51
        L50:
            return r2
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L30
        L55:
            if (r7 != r8) goto L7d
        L57:
            if (r4 == r3) goto L7d
            int r4 = r4 + 1
            goto L16
        L5c:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
        L62:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r15.next()
            f2.t0<java.lang.Object, java.lang.Object> r3 = r14.observations
            boolean r3 = b4.g.e(r3, r0)
            if (r3 != 0) goto L7c
            f2.t0<java.lang.Object, java.lang.Object> r3 = r14.derivedStates
            boolean r0 = b4.g.e(r3, r0)
            if (r0 == 0) goto L62
        L7c:
            return r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3839h0.o(java.util.Set):boolean");
    }

    @Override // kotlin.InterfaceC3944w0
    public InterfaceC3885n4 p(InterfaceC3885n4 shouldPause) {
        InterfaceC3885n4 interfaceC3885n4 = this.shouldPause;
        this.shouldPause = shouldPause;
        return interfaceC3885n4;
    }

    @Override // kotlin.InterfaceC3953x2
    public InterfaceC3792a3 q(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        return I(G(), content);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC3944w0
    public void r(Set<? extends Object> values) {
        Object obj;
        Object objJ;
        do {
            obj = this.pendingModifications.get();
            if (obj == null || s.e(obj, C3846i0.f91535a)) {
                objJ = values;
            } else if (obj instanceof Set) {
                objJ = new Set[]{obj, values};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.pendingModifications).toString());
                }
                s.g(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objJ = kotlin.collections.n.J((Set[]) obj, values);
            }
        } while (!androidx.camera.view.i.a(this.pendingModifications, obj, objJ));
        if (obj == null) {
            synchronized (this.lock) {
                L();
                j0 j0Var = j0.f45804a;
            }
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public void s() {
        synchronized (this.lock) {
            try {
                E(this.changes);
                L();
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        h4.t tVar = this.rememberManager;
                        try {
                            tVar.r(this.abandonSet, this.composer.N0());
                            tVar.j();
                            tVar.i();
                        } catch (Throwable th3) {
                            tVar.i();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    x();
                    throw th4;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public boolean t() {
        return this.composer.getIsComposing();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // kotlin.InterfaceC3944w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.lock
            monitor-enter(r0)
            r14.T(r15)     // Catch: java.lang.Throwable -> L4f
            f2.t0<java.lang.Object, java.lang.Object> r1 = r14.derivedStates     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r1.e(r15)     // Catch: java.lang.Throwable -> L4f
            if (r15 == 0) goto L61
            boolean r1 = r15 instanceof f2.u0     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L5c
            f2.u0 r15 = (f2.u0) r15     // Catch: java.lang.Throwable -> L4f
            java.lang.Object[] r1 = r15.elements     // Catch: java.lang.Throwable -> L4f
            long[] r15 = r15.metadata     // Catch: java.lang.Throwable -> L4f
            int r2 = r15.length     // Catch: java.lang.Throwable -> L4f
            int r2 = r2 + (-2)
            if (r2 < 0) goto L61
            r3 = 0
            r4 = r3
        L1f:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L4f
            long r7 = ~r5     // Catch: java.lang.Throwable -> L4f
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L4f
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L4f
            z3.z0 r10 = (kotlin.InterfaceC3965z0) r10     // Catch: java.lang.Throwable -> L4f
            r14.T(r10)     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r15 = move-exception
            goto L65
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L55:
            if (r7 != r8) goto L61
        L57:
            if (r4 == r2) goto L61
            int r4 = r4 + 1
            goto L1f
        L5c:
            z3.z0 r15 = (kotlin.InterfaceC3965z0) r15     // Catch: java.lang.Throwable -> L4f
            r14.T(r15)     // Catch: java.lang.Throwable -> L4f
        L61:
            l30.j0 r15 = l30.j0.f45804a     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            return
        L65:
            monitor-exit(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3839h0.u(java.lang.Object):void");
    }

    @Override // kotlin.InterfaceC3944w0
    public void v(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        try {
            synchronized (this.lock) {
                K();
                try {
                    this.composer.n0(Y(), content, this.shouldPause);
                    j0 j0Var = j0.f45804a;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.abandonSet.isEmpty()) {
                    h4.t tVar = this.rememberManager;
                    try {
                        tVar.r(this.abandonSet, this.composer.N0());
                        tVar.j();
                        tVar.i();
                    } catch (Throwable th3) {
                        tVar.i();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                x();
                throw th4;
            }
        }
    }

    @Override // kotlin.InterfaceC3811d0
    public boolean w() {
        boolean z11;
        synchronized (this.lock) {
            z11 = g.f(this.invalidations) > 0;
        }
        return z11;
    }

    @Override // kotlin.InterfaceC3944w0
    public void x() {
        this.pendingModifications.set(null);
        this.changes.a();
        this.lateChanges.a();
        if (this.abandonSet.isEmpty()) {
            return;
        }
        h4.t tVar = this.rememberManager;
        try {
            tVar.r(this.abandonSet, this.composer.N0());
            tVar.j();
        } finally {
            tVar.i();
        }
    }

    @Override // kotlin.InterfaceC3944w0
    public void y() {
        h4.t tVar;
        synchronized (this.lock) {
            try {
                this.composer.k0();
                if (!this.abandonSet.isEmpty()) {
                    tVar = this.rememberManager;
                    try {
                        tVar.r(this.abandonSet, this.composer.N0());
                        tVar.j();
                        tVar.i();
                    } finally {
                    }
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        tVar = this.rememberManager;
                        try {
                            tVar.r(this.abandonSet, this.composer.N0());
                            tVar.j();
                            tVar.i();
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    x();
                    throw th3;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC3811d0
    public void z(p<? super InterfaceC3901q, ? super Integer, j0> content) {
        boolean zG = G();
        N();
        if (zG) {
            J(content);
        } else {
            H(content);
        }
    }

    public /* synthetic */ C3839h0(AbstractC3818e0 abstractC3818e0, InterfaceC3810d interfaceC3810d, h hVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC3818e0, interfaceC3810d, (i11 & 4) != 0 ? null : hVar);
    }
}
