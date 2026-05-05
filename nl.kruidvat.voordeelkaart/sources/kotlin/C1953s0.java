package kotlin;

import android.os.Build;
import android.util.Log;
import com.adyen.threeds2.R;
import d8.EmittableButton;
import d8.EmittableImage;
import d8.d;
import d8.t;
import d8.w;
import d8.x;
import e8.ActionModifier;
import e8.LambdaAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.z;
import m8.Alignment;
import m8.EmittableBox;
import m8.PaddingModifier;
import r8.d;

/* JADX INFO: renamed from: f8.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NormalizeCompositionTree.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a'\u0010\r\u001a\u00020\u0002*\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000f*\u00020\u0005H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00150\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010#\u001a\u00020\"*\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u00020\u0002*\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010(\u001a\u00020\u0015*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150'H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lf8/a1;", "root", "Ll30/j0;", "i", "(Lf8/a1;)V", "Ld8/p;", "container", "d", "(Ld8/p;)V", "k", "Lkotlin/Function1;", "Ld8/k;", "block", "m", "(Ld8/p;Lz30/l;)V", "", "", "", "Le8/f;", "n", "(Ld8/p;)Ljava/util/Map;", "Ld8/t;", "Ll30/s;", "f", "(Ld8/t;)Ll30/s;", "Ld8/o;", "view", "j", "(Ld8/o;)V", "l", "(Ld8/k;)Ld8/k;", "", "h", "(Ld8/k;)Z", "Lf8/b0;", "g", "(Ld8/t;)Lf8/b0;", "o", "(Ld8/t;)V", "", "e", "(Ljava/util/List;)Ld8/t;", "glance-appwidget_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1953s0 {

    /* JADX INFO: renamed from: f8.s0$a */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    public static final class a extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f27887b = new a();

        public a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf(bVar instanceof ActionModifier);
        }
    }

    /* JADX INFO: renamed from: f8.s0$b */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Ll30/s;", "Ld8/t;", "acc", "Ld8/t$b;", "cur", "a", "(Ll30/s;Ld8/t$b;)Ll30/s;"}, k = 3, mv = {1, 8, 0})
    public static final class b extends u implements z30.p<l30.s<? extends ActionModifier, ? extends d8.t>, t.b, l30.s<? extends ActionModifier, ? extends d8.t>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f27888b = new b();

        public b() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.s<ActionModifier, d8.t> invoke(l30.s<? extends ActionModifier, ? extends d8.t> sVar, t.b bVar) {
            return bVar instanceof ActionModifier ? z.a(bVar, sVar.d()) : z.a(sVar.c(), sVar.d().a(bVar));
        }
    }

    /* JADX INFO: renamed from: f8.s0$c */
    /* JADX INFO: compiled from: NormalizeCompositionTree.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class c extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f27889b = new c();

        c() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf((bVar instanceof m8.q) || (bVar instanceof m8.j) || (bVar instanceof CornerRadiusModifier));
        }
    }

    /* JADX INFO: renamed from: f8.s0$d */
    /* JADX INFO: compiled from: NormalizeCompositionTree.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lf8/b0;", "acc", "Ld8/t$b;", "modifier", "a", "(Lf8/b0;Ld8/t$b;)Lf8/b0;"}, k = 3, mv = {1, 8, 0})
    static final class d extends u implements z30.p<ExtractedSizeModifiers, t.b, ExtractedSizeModifiers> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f27890b = new d();

        d() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExtractedSizeModifiers invoke(ExtractedSizeModifiers extractedSizeModifiers, t.b bVar) {
            return ((bVar instanceof m8.q) || (bVar instanceof m8.j) || (bVar instanceof CornerRadiusModifier)) ? ExtractedSizeModifiers.d(extractedSizeModifiers, extractedSizeModifiers.f().a(bVar), null, 2, null) : ExtractedSizeModifiers.d(extractedSizeModifiers, null, extractedSizeModifiers.e().a(bVar), 1, null);
        }
    }

    /* JADX INFO: renamed from: f8.s0$e */
    /* JADX INFO: compiled from: NormalizeCompositionTree.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld8/k;", "view", "a", "(Ld8/k;)Ld8/k;"}, k = 3, mv = {1, 8, 0})
    static final class e extends u implements z30.l<d8.k, d8.k> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f27891b = new e();

        e() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d8.k invoke(d8.k kVar) {
            if (kVar instanceof d8.o) {
                C1953s0.j((d8.o) kVar);
            }
            return C1953s0.l(kVar);
        }
    }

    /* JADX INFO: renamed from: f8.s0$f */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class f extends u implements z30.p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f27892b = new f();

        public f() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    /* JADX INFO: renamed from: f8.s0$g */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class g extends u implements z30.p<m8.q, t.b, m8.q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f27893b = new g();

        public g() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.q invoke(m8.q qVar, t.b bVar) {
            return bVar instanceof m8.q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.s0$h */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class h extends u implements z30.p<m8.j, t.b, m8.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f27894b = new h();

        public h() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.j invoke(m8.j jVar, t.b bVar) {
            return bVar instanceof m8.j ? bVar : jVar;
        }
    }

    /* JADX INFO: renamed from: f8.s0$i */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class i extends u implements z30.p<m8.q, t.b, m8.q> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f27895b = new i();

        public i() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m8.q invoke(m8.q qVar, t.b bVar) {
            return bVar instanceof m8.q ? bVar : qVar;
        }
    }

    /* JADX INFO: renamed from: f8.s0$j */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    public static final class j extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f27896b = new j();

        public j() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf(bVar instanceof d.BackgroundModifier);
        }
    }

    /* JADX INFO: renamed from: f8.s0$k */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Ll30/s;", "Ld8/t;", "acc", "Ld8/t$b;", "cur", "a", "(Ll30/s;Ld8/t$b;)Ll30/s;"}, k = 3, mv = {1, 8, 0})
    public static final class k extends u implements z30.p<l30.s<? extends d.BackgroundModifier, ? extends d8.t>, t.b, l30.s<? extends d.BackgroundModifier, ? extends d8.t>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f27897b = new k();

        public k() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.s<d.BackgroundModifier, d8.t> invoke(l30.s<? extends d.BackgroundModifier, ? extends d8.t> sVar, t.b bVar) {
            return bVar instanceof d.BackgroundModifier ? z.a(bVar, sVar.d()) : z.a(sVar.c(), sVar.d().a(bVar));
        }
    }

    /* JADX INFO: renamed from: f8.s0$l */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    public static final class l extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f27898b = new l();

        public l() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf(bVar instanceof d.BackgroundModifier);
        }
    }

    /* JADX INFO: renamed from: f8.s0$m */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Ll30/s;", "Ld8/t;", "acc", "Ld8/t$b;", "cur", "a", "(Ll30/s;Ld8/t$b;)Ll30/s;"}, k = 3, mv = {1, 8, 0})
    public static final class m extends u implements z30.p<l30.s<? extends d.BackgroundModifier, ? extends d8.t>, t.b, l30.s<? extends d.BackgroundModifier, ? extends d8.t>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f27899b = new m();

        public m() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.s<d.BackgroundModifier, d8.t> invoke(l30.s<? extends d.BackgroundModifier, ? extends d8.t> sVar, t.b bVar) {
            return bVar instanceof d.BackgroundModifier ? z.a(bVar, sVar.d()) : z.a(sVar.c(), sVar.d().a(bVar));
        }
    }

    /* JADX INFO: renamed from: f8.s0$n */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    public static final class n extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f27900b = new n();

        public n() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf(bVar instanceof d8.d);
        }
    }

    /* JADX INFO: renamed from: f8.s0$o */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Ll30/s;", "Ld8/t;", "acc", "Ld8/t$b;", "cur", "a", "(Ll30/s;Ld8/t$b;)Ll30/s;"}, k = 3, mv = {1, 8, 0})
    public static final class o extends u implements z30.p<l30.s<? extends d8.d, ? extends d8.t>, t.b, l30.s<? extends d8.d, ? extends d8.t>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f27901b = new o();

        public o() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.s<d8.d, d8.t> invoke(l30.s<? extends d8.d, ? extends d8.t> sVar, t.b bVar) {
            return bVar instanceof d8.d ? z.a(bVar, sVar.d()) : z.a(sVar.c(), sVar.d().a(bVar));
        }
    }

    /* JADX INFO: renamed from: f8.s0$p */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    public static final class p extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f27902b = new p();

        public p() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf(bVar instanceof ActionModifier);
        }
    }

    /* JADX INFO: renamed from: f8.s0$q */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Ll30/s;", "Ld8/t;", "acc", "Ld8/t$b;", "cur", "a", "(Ll30/s;Ld8/t$b;)Ll30/s;"}, k = 3, mv = {1, 8, 0})
    public static final class q extends u implements z30.p<l30.s<? extends ActionModifier, ? extends d8.t>, t.b, l30.s<? extends ActionModifier, ? extends d8.t>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final q f27903b = new q();

        public q() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l30.s<ActionModifier, d8.t> invoke(l30.s<? extends ActionModifier, ? extends d8.t> sVar, t.b bVar) {
            return bVar instanceof ActionModifier ? z.a(bVar, sVar.d()) : z.a(sVar.c(), sVar.d().a(bVar));
        }
    }

    /* JADX INFO: renamed from: f8.s0$r */
    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Ld8/t$b;", "cur", "a", "(Ljava/lang/Object;Ld8/t$b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    public static final class r extends u implements z30.p<PaddingModifier, t.b, PaddingModifier> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r f27904b = new r();

        public r() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PaddingModifier invoke(PaddingModifier paddingModifier, t.b bVar) {
            return bVar instanceof PaddingModifier ? bVar : paddingModifier;
        }
    }

    /* JADX INFO: renamed from: f8.s0$s */
    /* JADX INFO: compiled from: NormalizeCompositionTree.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ld8/t$b;", "it", "", "a", "(Ld8/t$b;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class s extends u implements z30.l<t.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d8.k f27906c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(boolean z11, d8.k kVar) {
            super(1);
            this.f27905b = z11;
            this.f27906c = kVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(t.b bVar) {
            return Boolean.valueOf((bVar instanceof d.BackgroundModifier) || (this.f27905b && Build.VERSION.SDK_INT <= 30) || ((bVar instanceof ActionModifier) && !C1953s0.h(this.f27906c)));
        }
    }

    /* JADX INFO: renamed from: f8.s0$t */
    /* JADX INFO: compiled from: NormalizeCompositionTree.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "count", "Ld8/t$b;", "modifier", "a", "(ILd8/t$b;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0})
    static final class t extends u implements z30.p<Integer, t.b, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f27907b = new t();

        t() {
            super(2);
        }

        public final Integer a(int i11, t.b bVar) {
            if (bVar instanceof ActionModifier) {
                i11++;
            }
            return Integer.valueOf(i11);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, t.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    private static final void d(d8.p pVar) {
        if (!pVar.b().isEmpty()) {
            List<d8.k> listB = pVar.b();
            if (listB == null || !listB.isEmpty()) {
                Iterator<T> it = listB.iterator();
                while (it.hasNext()) {
                    if (!(((d8.k) it.next()) instanceof EmittableSizeBox)) {
                    }
                }
            }
            for (d8.k kVar : pVar.b()) {
                kotlin.jvm.internal.s.g(kVar, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
                EmittableSizeBox emittableSizeBox = (EmittableSizeBox) kVar;
                if (emittableSizeBox.b().size() != 1) {
                    EmittableBox emittableBox = new EmittableBox();
                    kotlin.collections.u.D(emittableBox.b(), emittableSizeBox.b());
                    emittableSizeBox.b().clear();
                    emittableSizeBox.b().add(emittableBox);
                }
            }
            return;
        }
        if (pVar.b().size() == 1) {
            return;
        }
        EmittableBox emittableBox2 = new EmittableBox();
        kotlin.collections.u.D(emittableBox2.b(), pVar.b());
        pVar.b().clear();
        pVar.b().add(emittableBox2);
    }

    private static final d8.t e(List<d8.t> list) {
        d8.t tVarA;
        t.Companion companion = d8.t.INSTANCE;
        for (d8.t tVar : list) {
            if (tVar != null && (tVarA = companion.a(tVar)) != null) {
                companion = tVarA;
            }
        }
        return companion;
    }

    private static final l30.s<LambdaAction, d8.t> f(d8.t tVar) {
        l30.s sVarA = tVar.g(a.f27887b) ? (l30.s) tVar.f(z.a(null, d8.t.INSTANCE), b.f27888b) : z.a(null, tVar);
        ActionModifier actionModifier = (ActionModifier) sVarA.a();
        d8.t tVar2 = (d8.t) sVarA.b();
        e8.a action = actionModifier != null ? actionModifier.getAction() : null;
        if (action instanceof LambdaAction) {
            return z.a(action, tVar2);
        }
        if (action instanceof g8.d) {
            g8.d dVar = (g8.d) action;
            if (dVar.d() instanceof LambdaAction) {
                return z.a(dVar.d(), tVar2);
            }
        }
        return z.a(null, tVar2);
    }

    private static final ExtractedSizeModifiers g(d8.t tVar) {
        return tVar.g(c.f27889b) ? (ExtractedSizeModifiers) tVar.f(new ExtractedSizeModifiers(null, null, 3, null), d.f27890b) : new ExtractedSizeModifiers(null, tVar, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(d8.k kVar) {
        if ((kVar instanceof C1966z) || (kVar instanceof C1962x) || (kVar instanceof C1954t)) {
            return true;
        }
        return (kVar instanceof EmittableButton) && Build.VERSION.SDK_INT >= 31;
    }

    public static final void i(RemoteViewsRoot remoteViewsRoot) {
        d(remoteViewsRoot);
        k(remoteViewsRoot);
        m(remoteViewsRoot, e.f27891b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(d8.o oVar) {
        EmittableBox emittableBox = new EmittableBox();
        kotlin.collections.u.D(emittableBox.b(), oVar.b());
        emittableBox.i(oVar.getAlignment());
        emittableBox.e(oVar.getModifier());
        oVar.b().clear();
        oVar.b().add(emittableBox);
        oVar.i(Alignment.INSTANCE.b());
    }

    private static final void k(d8.p pVar) {
        r8.d dVar;
        r8.d dVar2;
        List<d8.k> listB;
        for (d8.k kVar : pVar.b()) {
            if (kVar instanceof d8.p) {
                k((d8.p) kVar);
            }
        }
        m8.j jVar = (m8.j) pVar.getModifier().f(null, f.f27892b);
        if (jVar == null || (dVar = jVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) == null) {
            dVar = d.e.f64818a;
        }
        if ((dVar instanceof d.e) && ((listB = pVar.b()) == null || !listB.isEmpty())) {
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m8.j jVar2 = (m8.j) ((d8.k) it.next()).getModifier().f(null, h.f27894b);
                if ((jVar2 != null ? jVar2.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : null) instanceof d.c) {
                    pVar.e(m8.o.a(pVar.getModifier()));
                    break;
                }
            }
        }
        m8.q qVar = (m8.q) pVar.getModifier().f(null, g.f27893b);
        if (qVar == null || (dVar2 = qVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) == null) {
            dVar2 = d.e.f64818a;
        }
        if (dVar2 instanceof d.e) {
            List<d8.k> listB2 = pVar.b();
            if (listB2 == null || !listB2.isEmpty()) {
                Iterator<T> it2 = listB2.iterator();
                while (it2.hasNext()) {
                    m8.q qVar2 = (m8.q) ((d8.k) it2.next()).getModifier().f(null, i.f27895b);
                    if ((qVar2 != null ? qVar2.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : null) instanceof d.c) {
                        pVar.e(m8.o.c(pVar.getModifier()));
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d8.k l(d8.k kVar) {
        EmittableImage emittableImage;
        EmittableImage emittableImage2;
        r8.a colorProvider;
        if ((kVar instanceof d8.o) || (kVar instanceof EmittableSizeBox)) {
            return kVar;
        }
        boolean z11 = kVar instanceof EmittableButton;
        if (z11 && Build.VERSION.SDK_INT > 30) {
            d8.t modifier = kVar.getModifier();
            l30.s sVarA = modifier.g(j.f27896b) ? (l30.s) modifier.f(z.a(null, d8.t.INSTANCE), k.f27897b) : z.a(null, modifier);
            d.BackgroundModifier backgroundModifier = (d.BackgroundModifier) sVarA.a();
            d8.t tVar = (d8.t) sVarA.b();
            if (backgroundModifier != null) {
                Log.w("GlanceAppWidget", "Glance Buttons should not have a background image modifier. Consider an image with a clickable modifier.");
                kVar.e(tVar);
            }
            d8.t modifier2 = kVar.getModifier();
            l30.s sVarA2 = modifier2.g(l.f27898b) ? (l30.s) modifier2.f(z.a(null, d8.t.INSTANCE), m.f27899b) : z.a(null, modifier2);
            d.BackgroundModifier backgroundModifier2 = (d.BackgroundModifier) sVarA2.a();
            d8.t tVar2 = (d8.t) sVarA2.b();
            if (backgroundModifier2 != null) {
                Log.w("GlanceAppWidget", "Glance Buttons should not have a background color modifier. Consider a tinted image with a clickable modifier");
                kVar.e(tVar2);
            }
        }
        if (!kVar.getModifier().g(new s(z11, kVar))) {
            return kVar;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        d8.t modifier3 = kVar.getModifier();
        l30.s sVarA3 = modifier3.g(n.f27900b) ? (l30.s) modifier3.f(z.a(null, d8.t.INSTANCE), o.f27901b) : z.a(null, modifier3);
        d8.d dVar = (d8.d) sVarA3.a();
        d8.t tVar3 = (d8.t) sVarA3.b();
        if (dVar == null) {
            emittableImage = null;
        } else if (z11) {
            emittableImage = new EmittableImage();
            emittableImage.e(m8.o.b(d8.t.INSTANCE));
            emittableImage.h(w.b(C1955t0.f27908a));
            d.BackgroundModifier backgroundModifier3 = dVar instanceof d.BackgroundModifier ? (d.BackgroundModifier) dVar : null;
            if (backgroundModifier3 != null && (colorProvider = backgroundModifier3.getColorProvider()) != null) {
                emittableImage.f(new TintAndAlphaColorFilterParams(colorProvider));
            }
            emittableImage.g(m8.e.INSTANCE.b());
        } else if (dVar instanceof d.BackgroundModifier) {
            emittableImage = new EmittableImage();
            emittableImage.e(m8.o.b(d8.t.INSTANCE));
            d.BackgroundModifier backgroundModifier4 = (d.BackgroundModifier) dVar;
            emittableImage.h(backgroundModifier4.getImageProvider());
            emittableImage.g(backgroundModifier4.getContentScale());
            d8.g colorFilter = backgroundModifier4.getColorFilter();
            emittableImage.f(colorFilter != null ? colorFilter.getColorFilterParams() : null);
        } else {
            if (dVar instanceof d.BackgroundModifier) {
                arrayList2.add(dVar);
            }
            emittableImage = null;
        }
        o(tVar3);
        l30.s sVarA4 = tVar3.g(p.f27902b) ? (l30.s) tVar3.f(z.a(null, d8.t.INSTANCE), q.f27903b) : z.a(null, tVar3);
        ActionModifier actionModifier = (ActionModifier) sVarA4.a();
        d8.t tVar4 = (d8.t) sVarA4.b();
        arrayList.add(actionModifier);
        if (actionModifier == null || h(kVar)) {
            emittableImage2 = null;
        } else {
            int rippleOverride = actionModifier.getRippleOverride();
            x xVarB = rippleOverride != 0 ? w.b(rippleOverride) : z11 ? w.b(C1955t0.f27909b) : w.b(C1955t0.f27910c);
            emittableImage2 = new EmittableImage();
            emittableImage2.e(m8.o.b(d8.t.INSTANCE));
            emittableImage2.h(xVarB);
        }
        ExtractedSizeModifiers extractedSizeModifiersG = g(tVar4);
        d8.t sizeModifiers = extractedSizeModifiersG.getSizeModifiers();
        d8.t nonSizeModifiers = extractedSizeModifiersG.getNonSizeModifiers();
        arrayList.add(sizeModifiers);
        arrayList2.add(m8.o.b(nonSizeModifiers));
        if (kVar instanceof EmittableButton) {
            t.Companion companion = d8.t.INSTANCE;
            EmittableButton emittableButton = (EmittableButton) kVar;
            arrayList.add(C1908d.a(companion, emittableButton.getEnabled()));
            kVar = d8.f.a(emittableButton);
            if (kVar.getModifier().f(null, r.f27904b) == null) {
                arrayList2.add(m8.m.c(companion, l6.i.j(16), l6.i.j(8)));
            }
        }
        EmittableBox emittableBox = new EmittableBox();
        emittableBox.e(e(arrayList));
        kVar.e(e(arrayList2));
        if (z11) {
            emittableBox.i(Alignment.INSTANCE.a());
        }
        d8.r.b(emittableBox, emittableImage);
        d8.r.a(emittableBox, kVar);
        d8.r.b(emittableBox, emittableImage2);
        return emittableBox;
    }

    private static final void m(d8.p pVar, z30.l<? super d8.k, ? extends d8.k> lVar) {
        int i11 = 0;
        for (Object obj : pVar.b()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            d8.k kVarInvoke = lVar.invoke((d8.k) obj);
            pVar.b().set(i11, kVarInvoke);
            if (kVarInvoke instanceof d8.p) {
                m((d8.p) kVarInvoke, lVar);
            }
            i11 = i12;
        }
    }

    public static final Map<String, List<LambdaAction>> n(d8.p pVar) {
        List<d8.k> listB = pVar.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i11 = 0;
        for (Object obj : listB) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            d8.k kVar = (d8.k) obj;
            l30.s<LambdaAction, d8.t> sVarF = f(kVar.getModifier());
            LambdaAction lambdaActionA = sVarF.a();
            d8.t tVarB = sVarF.b();
            if (lambdaActionA != null && !(kVar instanceof EmittableSizeBox) && !(kVar instanceof d8.o)) {
                String str = lambdaActionA.getKey() + '+' + i11;
                LambdaAction lambdaAction = new LambdaAction(str, lambdaActionA.c());
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(lambdaAction);
                kVar.e(tVarB.a(new ActionModifier(lambdaAction, 0, 2, null)));
            }
            if (kVar instanceof d8.p) {
                for (Map.Entry<String, List<LambdaAction>> entry : n((d8.p) kVar).entrySet()) {
                    String key = entry.getKey();
                    List<LambdaAction> value = entry.getValue();
                    Object arrayList2 = linkedHashMap.get(key);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(key, arrayList2);
                    }
                    ((List) arrayList2).addAll(value);
                }
            }
            i11 = i12;
        }
        return linkedHashMap;
    }

    private static final void o(d8.t tVar) {
        if (((Number) tVar.f(0, t.f27907b)).intValue() > 1) {
            Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
        }
    }
}
