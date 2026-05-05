package oc0;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.repository.CachePolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1431l;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import nl.kruidvat.customer.app.ui.gandalf.composable.g1;
import pz.GandalfUIComponentProperties;
import qz.i0;
import vz.GandalfUIHomepage;
import vz.GandalfUIMultipleHP;
import x60.r;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: GandalfUIUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0018\u001a\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001d\u001a\u00020\u001c2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u001c2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0086@¢\u0006\u0004\b\u001f\u0010 J4\u0010\"\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0086@¢\u0006\u0004\b\"\u0010#J,\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0006\u0010!\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0086@¢\u0006\u0004\b&\u0010'JC\u0010)\u001a\b\u0012\u0004\u0012\u00020%0\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Loc0/b;", "", "Lgz/a;", "gandalfUIRepository", "<init>", "(Lgz/a;)V", "", "Lvz/a;", "pages", "", "currentPageId", "Ll30/s;", "", "i", "(Ljava/util/List;Ljava/lang/String;)Ll30/s;", "Lqz/i0;", "banners", "blockIndex", "Lkotlin/Function1;", "Ll30/j0;", "onBannerClick", "Lkotlin/Function0;", "onShowAllClick", "Lqz/l;", "b", "(Ljava/util/List;ILz30/l;Lz30/a;)Lqz/l;", "userSegments", "currentSelectedPageId", "Loc0/b$a;", "e", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "segments", "Lpz/a;", "d", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "components", "h", "(Ljava/util/List;Lz30/l;Lz30/a;)Ljava/util/List;", "a", "Lgz/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f57124b = gz.a.f33052b;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final gz.a gandalfUIRepository;

    /* JADX INFO: compiled from: GandalfUIUseCase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Loc0/b$a;", "", "<init>", "()V", "c", "b", "a", "Loc0/b$a$a;", "Loc0/b$a$b;", "Loc0/b$a$c;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a {

        /* JADX INFO: renamed from: oc0.b$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: GandalfUIUseCase.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Loc0/b$a$a;", "Loc0/b$a;", "", "reason", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getReason", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class Empty extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final String reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Empty(String reason) {
                super(null);
                s.i(reason, "reason");
                this.reason = reason;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Empty) && s.e(this.reason, ((Empty) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Empty(reason=" + this.reason + ")";
            }
        }

        /* JADX INFO: renamed from: oc0.b$a$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: GandalfUIUseCase.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0016\u0010\u001f¨\u0006 "}, d2 = {"Loc0/b$a$b;", "Loc0/b$a;", "Lvz/c;", "response", "", "selectedPageUrl", "", "selectedIndex", "", "Lpz/a;", "components", "<init>", "(Lvz/c;Ljava/lang/String;ILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lvz/c;", "b", "()Lvz/c;", "Ljava/lang/String;", "d", "c", "I", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class MultiplePages extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final GandalfUIMultipleHP response;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final String selectedPageUrl;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            private final int selectedIndex;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
            private final List<pz.a> components;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MultiplePages(GandalfUIMultipleHP response, String selectedPageUrl, int i11, List<? extends pz.a> components) {
                super(null);
                s.i(response, "response");
                s.i(selectedPageUrl, "selectedPageUrl");
                s.i(components, "components");
                this.response = response;
                this.selectedPageUrl = selectedPageUrl;
                this.selectedIndex = i11;
                this.components = components;
            }

            public final List<pz.a> a() {
                return this.components;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final GandalfUIMultipleHP getResponse() {
                return this.response;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getSelectedIndex() {
                return this.selectedIndex;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getSelectedPageUrl() {
                return this.selectedPageUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MultiplePages)) {
                    return false;
                }
                MultiplePages multiplePages = (MultiplePages) other;
                return s.e(this.response, multiplePages.response) && s.e(this.selectedPageUrl, multiplePages.selectedPageUrl) && this.selectedIndex == multiplePages.selectedIndex && s.e(this.components, multiplePages.components);
            }

            public int hashCode() {
                return (((((this.response.hashCode() * 31) + this.selectedPageUrl.hashCode()) * 31) + Integer.hashCode(this.selectedIndex)) * 31) + this.components.hashCode();
            }

            public String toString() {
                return "MultiplePages(response=" + this.response + ", selectedPageUrl=" + this.selectedPageUrl + ", selectedIndex=" + this.selectedIndex + ", components=" + this.components + ")";
            }
        }

        /* JADX INFO: renamed from: oc0.b$a$c, reason: from toString */
        /* JADX INFO: compiled from: GandalfUIUseCase.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Loc0/b$a$c;", "Loc0/b$a;", "", "Lpz/a;", "components", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class SinglePage extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final List<pz.a> components;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public SinglePage(List<? extends pz.a> components) {
                super(null);
                s.i(components, "components");
                this.components = components;
            }

            public final List<pz.a> a() {
                return this.components;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SinglePage) && s.e(this.components, ((SinglePage) other).components);
            }

            public int hashCode() {
                return this.components.hashCode();
            }

            public String toString() {
                return "SinglePage(components=" + this.components + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: oc0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GandalfUIUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.domain.GandalfUIUseCase$fetchHomepages$2", f = "GandalfUIUseCase.kt", l = {R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loc0/b$a;", "<anonymous>", "()Loc0/b$a;"}, k = 3, mv = {2, 2, 0})
    static final class C0891b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57132a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f57134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f57135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List<String> f57136e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0891b(String str, String str2, List<String> list, Continuation<? super C0891b> continuation) {
            super(1, continuation);
            this.f57134c = str;
            this.f57135d = str2;
            this.f57136e = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return b.this.new C0891b(this.f57134c, this.f57135d, this.f57136e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57132a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            b bVar = b.this;
            String str = this.f57134c;
            String str2 = this.f57135d;
            List<String> list = this.f57136e;
            this.f57132a = 1;
            Object objF2 = bVar.f(str, str2, list, this);
            return objF2 == objF ? objF : objF2;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super a> continuation) {
            return ((C0891b) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: GandalfUIUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.domain.GandalfUIUseCase$fetchHomepages$3", f = "GandalfUIUseCase.kt", l = {46}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "<unused var>", "Loc0/b$a;", "<anonymous>", "(Ljava/lang/Throwable;)Loc0/b$a;"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<Throwable, Continuation<? super a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57137a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<String> f57139c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f57139c = list;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Throwable th2, Continuation<? super a> continuation) {
            return ((c) create(th2, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(this.f57139c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57137a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            b bVar = b.this;
            List<String> list = this.f57139c;
            this.f57137a = 1;
            Object objG = bVar.g(list, this);
            return objG == objF ? objF : objG;
        }
    }

    /* JADX INFO: compiled from: GandalfUIUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.domain.GandalfUIUseCase", f = "GandalfUIUseCase.kt", l = {R.styleable.AppCompatTheme_homeAsUpIndicator, R.styleable.AppCompatTheme_popupMenuStyle}, m = "fetchMultipleHomepages", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f57142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f57143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f57144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f57145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f57146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f57147h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f57148i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f57150k;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57148i = obj;
            this.f57150k |= Integer.MIN_VALUE;
            return b.this.f(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: GandalfUIUseCase.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.home.domain.GandalfUIUseCase", f = "GandalfUIUseCase.kt", l = {R.styleable.AppCompatTheme_dialogCornerRadius}, m = "fetchSingleHomepage", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f57151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f57152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f57153c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f57155e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57153c = obj;
            this.f57155e |= Integer.MIN_VALUE;
            return b.this.g(null, this);
        }
    }

    public b(gz.a gandalfUIRepository) {
        s.i(gandalfUIRepository, "gandalfUIRepository");
        this.gandalfUIRepository = gandalfUIRepository;
    }

    private final qz.l b(final List<i0> banners, int blockIndex, final z30.l<? super String, j0> onBannerClick, final z30.a<j0> onShowAllClick) {
        return new qz.l(GandalfUIComponentProperties.b(((i0) u.s0(banners)).getProperties(), null, null, null, null, null, null, null, null, null, "PromoBlock_" + blockIndex, "PromoBlockComponent", "promo_block_" + System.currentTimeMillis() + "_" + blockIndex, null, null, null, null, null, null, 258559, null), h4.m.c(-1268111480, true, new q() { // from class: oc0.a
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return b.c(banners, onBannerClick, onShowAllClick, (GandalfUIComponentProperties) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(List list, z30.l lVar, z30.a aVar, GandalfUIComponentProperties unused$var$, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(unused$var$, "$unused$var$");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1268111480, i11, -1, "nl.kruidvat.customer.app.ui.home.domain.GandalfUIUseCase.createPromoBlock.<anonymous> (GandalfUIUseCase.kt:189)");
            }
            g1.h(list, "homepage", lVar, aVar, interfaceC3901q, 48, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private final l30.s<GandalfUIHomepage, Integer> i(List<GandalfUIHomepage> pages, String currentPageId) {
        if (currentPageId == null) {
            return z.a(u.s0(pages), 0);
        }
        Iterator<GandalfUIHomepage> it = pages.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (s.e(it.next().getUrlLink(), currentPageId)) {
                break;
            }
            i11++;
        }
        Integer numValueOf = Integer.valueOf(i11);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        return z.a(pages.get(iIntValue), Integer.valueOf(iIntValue));
    }

    public final Object d(String str, List<String> list, Continuation<? super List<? extends pz.a>> continuation) {
        return this.gandalfUIRepository.a(str, list, new CachePolicy(CachePolicy.a.REFRESH, 0L, 2, null), continuation);
    }

    public final Object e(List<String> list, String str, Continuation<? super a> continuation) {
        String strF = nl.kruidvat.customer.app.core.c.INSTANCE.f();
        return (strF == null || r.q0(strF)) ? g(list, continuation) : C1431l.b(new C0891b(strF, str, list, null), new c(list, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r12, java.lang.String r13, java.util.List<java.lang.String> r14, kotlin.coroutines.Continuation<? super oc0.b.a> r15) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oc0.b.f(java.lang.String, java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.util.List<java.lang.String> r5, kotlin.coroutines.Continuation<? super oc0.b.a> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof oc0.b.e
            if (r0 == 0) goto L13
            r0 = r6
            oc0.b$e r0 = (oc0.b.e) r0
            int r1 = r0.f57155e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57155e = r1
            goto L18
        L13:
            oc0.b$e r0 = new oc0.b$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f57153c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f57155e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f57152b
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.f57151a
            java.util.List r5 = (java.util.List) r5
            l30.v.b(r6)
            goto L60
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            l30.v.b(r6)
            nl.kruidvat.customer.app.core.c$a r6 = nl.kruidvat.customer.app.core.c.INSTANCE
            java.lang.String r6 = r6.e()
            if (r6 == 0) goto L68
            int r2 = r6.length()
            if (r2 != 0) goto L4b
            goto L68
        L4b:
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r5)
            r0.f57151a = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.l.a(r6)
            r0.f57152b = r2
            r0.f57155e = r3
            java.lang.Object r6 = r4.d(r6, r5, r0)
            if (r6 != r1) goto L60
            return r1
        L60:
            java.util.List r6 = (java.util.List) r6
            oc0.b$a$c r5 = new oc0.b$a$c
            r5.<init>(r6)
            return r5
        L68:
            oc0.b$a$a r5 = new oc0.b$a$a
            java.lang.String r6 = "Gandalf URL is empty"
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oc0.b.g(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<pz.a> h(List<? extends pz.a> components, z30.l<? super String, j0> onBannerClick, z30.a<j0> onShowAllClick) {
        s.i(components, "components");
        s.i(onBannerClick, "onBannerClick");
        s.i(onShowAllClick, "onShowAllClick");
        if (components.isEmpty()) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (pz.a aVar : components) {
            if (aVar instanceof i0) {
                arrayList2.add(aVar);
            } else {
                if (!arrayList2.isEmpty()) {
                    arrayList.add(b(arrayList2, i11, onBannerClick, onShowAllClick));
                    arrayList2 = new ArrayList();
                    i11++;
                }
                arrayList.add(aVar);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(b(arrayList2, i11, onBannerClick, onShowAllClick));
        }
        return arrayList;
    }
}
