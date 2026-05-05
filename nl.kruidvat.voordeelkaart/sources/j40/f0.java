package j40;

import com.adyen.threeds2.R;
import j40.g1;
import j40.l3;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import n50.a;

/* JADX INFO: compiled from: KClassImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 ,*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0002^_B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R'\u00104\u001a\u0012\u0012\u000e\u0012\f0/R\b\u0012\u0004\u0012\u00028\u00000\u00000.8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002050\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010:\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010)R\u0016\u0010<\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010)R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010CR\u0014\u0010I\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0016\u0010M\u001a\u0004\u0018\u00010J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020P8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020T8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010VR\u0014\u0010]\u001a\u00020Z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006`"}, d2 = {"Lj40/f0;", "", "T", "Lj40/g1;", "Lg40/d;", "Lj40/b1;", "Lj40/h3;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lt50/b;", "classId", "Lu40/k;", "moduleData", "Lp40/e;", "W", "(Lt50/b;Lu40/k;)Lp40/e;", "V", "Lt50/f;", "name", "", "Lp40/y0;", "K", "(Lt50/f;)Ljava/util/Collection;", "Lp40/z;", "G", "", "index", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(I)Lp40/y0;", "value", "", "s", "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/Class;", "f", "()Ljava/lang/Class;", "Ll30/m;", "Lj40/f0$b;", "e", "Ll30/m;", "a0", "()Ll30/m;", "data", "Lp40/l;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "u", "simpleName", "t", "qualifiedName", "", "Lg40/q;", "getTypeParameters", "()Ljava/util/List;", "typeParameters", "r", "()Z", "isValue", "g0", "isInline", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "Ly40/f;", "getKmClass", "()Lkotlin/metadata/KmClass;", "kmClass", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "Ly40/b;", "getClassKind$kotlin_reflection", "()Lkotlin/metadata/ClassKind;", "classKind", "Ld60/k;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "Ly40/f0;", "getModality", "()Lkotlin/metadata/Modality;", "modality", "b", "a", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0<T> extends g1 implements g40.d<T>, b1, h3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<String> f41201g;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Class<T> jClass;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l30.m<f0<T>.b> data;

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0015\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\"\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u001eR-\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$0#8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0012\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R%\u0010.\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030+0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0012\u001a\u0004\b-\u0010'R#\u00103\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b/\u0010\f\u0012\u0004\b2\u0010)\u001a\u0004\b0\u00101R!\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0012\u001a\u0004\b6\u0010\u001aR!\u0010;\u001a\b\u0012\u0004\u0012\u0002080\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0012\u001a\u0004\b:\u0010\u001aR)\u0010>\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000+0\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u0012\u001a\u0004\b=\u0010\u001aR%\u0010B\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u0012\u001a\u0004\bA\u0010'R%\u0010E\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0012\u001a\u0004\bD\u0010'R%\u0010H\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u0012\u001a\u0004\bG\u0010'R%\u0010K\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u0012\u001a\u0004\bJ\u0010'R%\u0010N\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0012\u001a\u0004\bM\u0010'R%\u0010Q\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0012\u001a\u0004\bP\u0010'R%\u0010T\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0012\u001a\u0004\bS\u0010'R%\u0010W\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u0012\u001a\u0004\bV\u0010'¨\u0006X"}, d2 = {"Lj40/f0$b;", "Lj40/g1$b;", "Lj40/g1;", "<init>", "(Lj40/f0;)V", "Ljava/lang/Class;", "jClass", "", "C", "(Ljava/lang/Class;)Ljava/lang/String;", "Ly40/f;", "d", "Ll30/m;", "getKmClass", "()Lkotlin/metadata/KmClass;", "kmClass", "Lp40/e;", "e", "Lj40/l3$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "f", "getAnnotations", "()Ljava/util/List;", "annotations", "g", "R", "()Ljava/lang/String;", "simpleName", "h", "Q", "qualifiedName", "", "Lg40/g;", "i", "getConstructors", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lg40/d;", "j", "getNestedClasses", "nestedClasses", "k", "getObjectInstance", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "Lg40/q;", "l", m20.a.f49005b, "typeParameters", "Lg40/p;", "m", "getSupertypes", "supertypes", "n", "getSealedSubclasses", "sealedSubclasses", "Lj40/c0;", "o", "K", "declaredNonStaticMembers", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "declaredStaticMembers", "q", "N", "inheritedNonStaticMembers", "r", "O", "inheritedStaticMembers", "s", "I", "allNonStaticMembers", "t", "J", "allStaticMembers", "u", "getDeclaredMembers", "declaredMembers", "v", "getAllMembers", "allMembers", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b extends g1.b {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final /* synthetic */ g40.l<Object>[] f41204x = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "annotations", "getAnnotations()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "constructors", "getConstructors()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "supertypes", "getSupertypes()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final l30.m kmClass;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final l3.a descriptor;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final l3.a annotations;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final l3.a simpleName;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final l3.a qualifiedName;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final l3.a constructors;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private final l3.a nestedClasses;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final l30.m objectInstance;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final l3.a typeParameters;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final l3.a supertypes;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private final l3.a sealedSubclasses;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final l3.a declaredNonStaticMembers;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final l3.a declaredStaticMembers;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private final l3.a inheritedNonStaticMembers;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private final l3.a inheritedStaticMembers;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private final l3.a allNonStaticMembers;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private final l3.a allStaticMembers;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private final l3.a declaredMembers;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private final l3.a allMembers;

        public b() {
            super();
            l30.q qVar = l30.q.PUBLICATION;
            this.kmClass = l30.n.a(qVar, new g0(this));
            this.descriptor = l3.c(new r0(f0.this));
            this.annotations = l3.c(new t0(f0.this));
            this.simpleName = l3.c(new u0(f0.this, this));
            this.qualifiedName = l3.c(new v0(f0.this));
            this.constructors = l3.c(new w0(f0.this));
            this.nestedClasses = l3.c(new x0(this, f0.this));
            this.objectInstance = l30.n.a(qVar, new y0(this, f0.this));
            this.typeParameters = l3.c(new z0(this, f0.this));
            this.supertypes = l3.c(new a1(this, f0.this));
            this.sealedSubclasses = l3.c(new h0(f0.this, this));
            this.declaredNonStaticMembers = l3.c(new i0(f0.this));
            this.declaredStaticMembers = l3.c(new j0(f0.this));
            this.inheritedNonStaticMembers = l3.c(new k0(f0.this));
            this.inheritedStaticMembers = l3.c(new l0(f0.this));
            this.allNonStaticMembers = l3.c(new m0(this));
            this.allStaticMembers = l3.c(new n0(this));
            this.declaredMembers = l3.c(new o0(this));
            this.allMembers = l3.c(new p0(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List A(b bVar) {
            return kotlin.collections.u.P0(bVar.L(), bVar.O());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(f0 f0Var) {
            Annotation[] annotations = f0Var.f().getAnnotations();
            kotlin.jvm.internal.s.h(annotations, "getAnnotations(...)");
            ArrayList arrayList = new ArrayList();
            for (Annotation annotation : annotations) {
                if (!f0.f41201g.contains(y30.a.b(y30.a.a(annotation)).getName())) {
                    arrayList.add(annotation);
                }
            }
            return y3.t(arrayList);
        }

        private final String C(Class<?> jClass) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                kotlin.jvm.internal.s.f(simpleName);
                return x60.r.Z0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                kotlin.jvm.internal.s.f(simpleName);
                return x60.r.Y0(simpleName, '$', null, 2, null);
            }
            kotlin.jvm.internal.s.f(simpleName);
            return x60.r.Z0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List D(f0 f0Var) {
            Collection<p40.l> collectionF = f0Var.F();
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(collectionF, 10));
            Iterator<T> it = collectionF.iterator();
            while (it.hasNext()) {
                arrayList.add(new l1(f0Var, (p40.l) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List E(b bVar) {
            return kotlin.collections.u.P0(bVar.K(), bVar.L());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(f0 f0Var) {
            return f0Var.I(f0Var.e0(), g1.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection G(f0 f0Var) {
            return f0Var.I(f0Var.f0(), g1.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p40.e H(f0 f0Var) {
            t50.b bVarY = f0Var.Y();
            u40.k kVarB = f0Var.a0().getValue().b();
            p40.e eVarB = (bVarY.i() && f0Var.f().isAnnotationPresent(Metadata.class)) ? kVarB.a().b(bVarY) : p40.y.b(kVarB.b(), bVarY);
            return eVarB == null ? f0Var.W(bVarY, kVarB) : eVarB;
        }

        private final Collection<c0<?>> L() {
            T tB = this.declaredStaticMembers.b(this, f41204x[10]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (Collection) tB;
        }

        private final Collection<c0<?>> N() {
            T tB = this.inheritedNonStaticMembers.b(this, f41204x[11]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (Collection) tB;
        }

        private final Collection<c0<?>> O() {
            T tB = this.inheritedStaticMembers.b(this, f41204x[12]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (Collection) tB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection T(f0 f0Var) {
            return f0Var.I(f0Var.e0(), g1.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection U(f0 f0Var) {
            return f0Var.I(f0Var.f0(), g1.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y40.f V(b bVar) {
            p40.e eVarM = bVar.M();
            i60.m mVar = eVarM instanceof i60.m ? (i60.m) eVarM : null;
            if (mVar != null) {
                return z40.g.j(mVar.d1(), mVar.c1().g(), false, null, 6, null);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List W(b bVar, f0 f0Var) {
            y40.f fVarP = bVar.P();
            if (fVarP == null) {
                Class<?>[] declaredClasses = f0Var.f().getDeclaredClasses();
                kotlin.jvm.internal.s.h(declaredClasses, "getDeclaredClasses(...)");
                ArrayList arrayList = new ArrayList();
                for (Class<?> cls : declaredClasses) {
                    kotlin.jvm.internal.s.f(cls);
                    g40.d dVarE = y30.a.e(cls);
                    if (dVarE != null) {
                        arrayList.add(dVarE);
                    }
                }
                return arrayList;
            }
            t50.b bVarB = j3.b(fVarP.l());
            ClassLoader classLoaderJ = v40.f.j(f0Var.f());
            List<String> listM = fVarP.m();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = listM.iterator();
            while (it.hasNext()) {
                t50.f fVarI = t50.f.i((String) it.next());
                kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
                Class clsO = y3.o(classLoaderJ, bVarB.d(fVarI), 0, 2, null);
                g40.d dVarE2 = clsO != null ? y30.a.e(clsO) : null;
                if (dVarE2 != null) {
                    arrayList2.add(dVarE2);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object X(b bVar, f0 f0Var) throws IllegalAccessException {
            y40.f fVarP = bVar.P();
            if (fVarP == null || !(y40.a.a(fVarP) == y40.b.OBJECT || y40.a.a(fVarP) == y40.b.COMPANION_OBJECT)) {
                return null;
            }
            Object obj = ((y40.a.a(fVarP) != y40.b.COMPANION_OBJECT || kotlin.collections.u.h0(m40.d.f49197a.b(), j3.b(fVarP.l()).e())) ? f0Var.f().getDeclaredField("INSTANCE") : f0Var.f().getEnclosingClass().getDeclaredField(j3.c(fVarP.l()))).get(null);
            kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String Y(f0 f0Var) {
            if (f0Var.f().isAnonymousClass()) {
                return null;
            }
            t50.b bVarY = f0Var.Y();
            if (bVarY.i()) {
                return null;
            }
            return bVarY.a().a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List Z(f0 f0Var, b bVar) throws IllegalAccessException, InvocationTargetException {
            List listN;
            ClassLoader classLoaderJ = v40.f.j(f0Var.f());
            y40.f fVarP = bVar.P();
            if (fVarP != null) {
                List<String> listN2 = fVarP.n();
                listN = new ArrayList();
                Iterator<T> it = listN2.iterator();
                while (it.hasNext()) {
                    g40.d<?> dVarA = j3.a(classLoaderJ, (String) it.next());
                    if (dVarA != null) {
                        listN.add(dVarA);
                    }
                }
            } else {
                v40.b bVar2 = v40.b.f80047a;
                if (kotlin.jvm.internal.s.e(bVar2.f(f0Var.f()), Boolean.TRUE)) {
                    Class<?>[] clsArrC = bVar2.c(f0Var.f());
                    if (clsArrC != null) {
                        listN = new ArrayList(clsArrC.length);
                        for (Class<?> cls : clsArrC) {
                            listN.add(y30.a.e(cls));
                        }
                    } else {
                        listN = null;
                    }
                    if (listN == null) {
                        listN = kotlin.collections.u.n();
                    }
                } else {
                    listN = kotlin.collections.u.n();
                }
            }
            kotlin.jvm.internal.s.g(listN, "null cannot be cast to non-null type kotlin.collections.List<kotlin.reflect.KClass<out T of kotlin.reflect.jvm.internal.KClassImpl>>");
            return listN;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String a0(f0 f0Var, b bVar) {
            if (f0Var.f().isAnonymousClass()) {
                return null;
            }
            t50.b bVarY = f0Var.Y();
            if (bVarY.i()) {
                return bVar.C(f0Var.f());
            }
            String strB = bVarY.h().b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            return strB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List b0(b bVar, f0 f0Var) {
            Collection<k60.t0> collectionM = bVar.M().j().m();
            kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionM.size());
            for (k60.t0 t0Var : collectionM) {
                kotlin.jvm.internal.s.f(t0Var);
                arrayList.add(new d3(t0Var, new q0(t0Var, bVar, f0Var)));
            }
            if (!m40.j.v0(bVar.M())) {
                if (arrayList.isEmpty()) {
                    k60.e1 e1VarI = a60.e.m(bVar.M()).i();
                    kotlin.jvm.internal.s.h(e1VarI, "getAnyType(...)");
                    arrayList.add(new d3(e1VarI, s0.f41355a));
                } else {
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        p40.f kind = w50.i.e(((d3) it.next()).getType()).getKind();
                        kotlin.jvm.internal.s.h(kind, "getKind(...)");
                        if (kind != p40.f.INTERFACE && kind != p40.f.ANNOTATION_CLASS) {
                            break;
                        }
                    }
                    k60.e1 e1VarI2 = a60.e.m(bVar.M()).i();
                    kotlin.jvm.internal.s.h(e1VarI2, "getAnyType(...)");
                    arrayList.add(new d3(e1VarI2, s0.f41355a));
                }
            }
            return u60.a.c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type c0(k60.t0 t0Var, b bVar, f0 f0Var) {
            p40.h hVarH = t0Var.M0().h();
            if (!(hVarH instanceof p40.e)) {
                throw new i3("Supertype not a class: " + hVarH);
            }
            Class<?> clsQ = y3.q((p40.e) hVarH);
            if (clsQ == null) {
                throw new i3("Unsupported superclass of " + bVar + ": " + hVarH);
            }
            if (kotlin.jvm.internal.s.e(f0Var.f().getSuperclass(), clsQ)) {
                Type genericSuperclass = f0Var.f().getGenericSuperclass();
                kotlin.jvm.internal.s.f(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = f0Var.f().getInterfaces();
            kotlin.jvm.internal.s.h(interfaces, "getInterfaces(...)");
            int iY0 = kotlin.collections.n.y0(interfaces, clsQ);
            if (iY0 >= 0) {
                Type type = f0Var.f().getGenericInterfaces()[iY0];
                kotlin.jvm.internal.s.f(type);
                return type;
            }
            throw new i3("No superclass of " + bVar + " in Java reflection for " + hVarH);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Type d0() {
            return Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e0(b bVar, f0 f0Var) {
            List<p40.l1> listP = bVar.M().p();
            kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP, 10));
            for (p40.l1 l1Var : listP) {
                kotlin.jvm.internal.s.f(l1Var);
                arrayList.add(new g3(f0Var, l1Var));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List y(b bVar) {
            return kotlin.collections.u.P0(bVar.I(), bVar.J());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List z(b bVar) {
            return kotlin.collections.u.P0(bVar.K(), bVar.N());
        }

        public final Collection<c0<?>> I() {
            T tB = this.allNonStaticMembers.b(this, f41204x[13]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (Collection) tB;
        }

        public final Collection<c0<?>> J() {
            T tB = this.allStaticMembers.b(this, f41204x[14]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (Collection) tB;
        }

        public final Collection<c0<?>> K() {
            T tB = this.declaredNonStaticMembers.b(this, f41204x[9]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (Collection) tB;
        }

        public final p40.e M() {
            T tB = this.descriptor.b(this, f41204x[0]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (p40.e) tB;
        }

        public final y40.f P() {
            return (y40.f) this.kmClass.getValue();
        }

        public final String Q() {
            return (String) this.qualifiedName.b(this, f41204x[3]);
        }

        public final String R() {
            return (String) this.simpleName.b(this, f41204x[2]);
        }

        public final List<g40.q> S() {
            T tB = this.typeParameters.b(this, f41204x[6]);
            kotlin.jvm.internal.s.h(tB, "getValue(...)");
            return (List) tB;
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41225a;

        static {
            int[] iArr = new int[a.EnumC0778a.values().length];
            try {
                iArr[a.EnumC0778a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.EnumC0778a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.EnumC0778a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.EnumC0778a.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.EnumC0778a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.EnumC0778a.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f41225a = iArr;
        }
    }

    /* JADX INFO: compiled from: KClassImpl.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"j40/f0$d", "Ld60/f;", "", "Lp40/z;", "j", "()Ljava/util/List;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends d60.f {
        d(s40.k kVar, j60.n nVar) {
            super(nVar, kVar);
        }

        @Override // d60.f
        protected List<p40.z> j() {
            return kotlin.collections.u.n();
        }
    }

    static {
        Set<t50.b> setB = l40.a.f45890a.b();
        HashSet hashSet = new HashSet();
        Iterator<T> it = setB.iterator();
        while (it.hasNext()) {
            hashSet.add(((t50.b) it.next()).a().toString());
        }
        f41201g = hashSet;
    }

    public f0(Class<T> jClass) {
        kotlin.jvm.internal.s.i(jClass, "jClass");
        this.jClass = jClass;
        this.data = l30.n.a(l30.q.PUBLICATION, new d0(this));
    }

    private final p40.e V(t50.b classId, u40.k moduleData) {
        s40.k kVar = new s40.k(new s40.p(moduleData.b(), classId.f()), classId.h(), p40.e0.FINAL, p40.f.CLASS, kotlin.collections.u.e(moduleData.b().f().h().o()), p40.g1.f60915a, false, moduleData.a().u());
        kVar.J0(new d(kVar, moduleData.a().u()), kotlin.collections.a1.d(), null);
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p40.e W(t50.b classId, u40.k moduleData) {
        n50.a aVarE;
        if (f().isSynthetic()) {
            return V(classId, moduleData);
        }
        u40.f fVarA = u40.f.f75087c.a(f());
        a.EnumC0778a enumC0778aC = (fVarA == null || (aVarE = fVarA.e()) == null) ? null : aVarE.c();
        switch (enumC0778aC == null ? -1 : c.f41225a[enumC0778aC.ordinal()]) {
            case -1:
            case 6:
                throw new i3("Unresolved class: " + f() + " (kind = " + enumC0778aC + ')');
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 4:
                return V(classId, moduleData);
            case 5:
                throw new i3("Unknown class: " + f() + " (kind = " + enumC0778aC + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b X(f0 f0Var) {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t50.b Y() {
        return u3.f41371a.c(f());
    }

    private final y40.f c0() {
        return this.data.getValue().P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.y0 d0(g60.l0 deserializeToDescriptor, o50.o proto) {
        kotlin.jvm.internal.s.i(deserializeToDescriptor, "$this$deserializeToDescriptor");
        kotlin.jvm.internal.s.i(proto, "proto");
        return deserializeToDescriptor.x(proto, true);
    }

    @Override // j40.g1
    public Collection<p40.l> F() {
        p40.e eVarA = a();
        if (eVarA.getKind() == p40.f.INTERFACE || eVarA.getKind() == p40.f.OBJECT) {
            return kotlin.collections.u.n();
        }
        Collection<p40.d> collectionL = eVarA.l();
        kotlin.jvm.internal.s.h(collectionL, "getConstructors(...)");
        return collectionL;
    }

    @Override // j40.g1
    public Collection<p40.z> G(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        d60.k kVarE0 = e0();
        x40.d dVar = x40.d.FROM_REFLECTION;
        return kotlin.collections.u.P0(kVarE0.b(name, dVar), f0().b(name, dVar));
    }

    @Override // j40.g1
    public p40.y0 H(int index) {
        Class<?> declaringClass;
        if (kotlin.jvm.internal.s.e(f().getSimpleName(), "DefaultImpls") && (declaringClass = f().getDeclaringClass()) != null && declaringClass.isInterface()) {
            g40.d dVarE = y30.a.e(declaringClass);
            kotlin.jvm.internal.s.g(dVarE, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((f0) dVarE).H(index);
        }
        p40.e eVarA = a();
        i60.m mVar = eVarA instanceof i60.m ? (i60.m) eVarA : null;
        if (mVar != null) {
            o50.c cVarD1 = mVar.d1();
            h.f<o50.c, List<o50.o>> classLocalVariable = r50.a.f64511j;
            kotlin.jvm.internal.s.h(classLocalVariable, "classLocalVariable");
            o50.o oVar = (o50.o) q50.f.b(cVarD1, classLocalVariable, index);
            if (oVar != null) {
                return (p40.y0) y3.h(f(), oVar, mVar.c1().g(), mVar.c1().j(), mVar.f1(), e0.f41188a);
            }
        }
        return null;
    }

    @Override // j40.g1
    public Collection<p40.y0> K(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        d60.k kVarE0 = e0();
        x40.d dVar = x40.d.FROM_REFLECTION;
        return kotlin.collections.u.P0(kVarE0.c(name, dVar), f0().c(name, dVar));
    }

    public final y40.b Z() {
        y40.b bVarA;
        y40.f fVarC0 = c0();
        return (fVarC0 == null || (bVarA = y40.a.a(fVarC0)) == null) ? f().isAnnotation() ? y40.b.ANNOTATION_CLASS : f().isInterface() ? y40.b.INTERFACE : f().isEnum() ? y40.b.ENUM_CLASS : f().getSuperclass().isEnum() ? y40.b.ENUM_ENTRY : y40.b.CLASS : bVarA;
    }

    public final l30.m<f0<T>.b> a0() {
        return this.data;
    }

    @Override // j40.b1
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public p40.e getDescriptor() {
        return this.data.getValue().M();
    }

    public final d60.k e0() {
        return a().o().m();
    }

    public boolean equals(Object other) {
        return (other instanceof f0) && kotlin.jvm.internal.s.e(y30.a.c(this), y30.a.c((g40.d) other));
    }

    @Override // kotlin.jvm.internal.h
    public Class<T> f() {
        return this.jClass;
    }

    public final d60.k f0() {
        d60.k kVarI0 = a().i0();
        kotlin.jvm.internal.s.h(kVarI0, "getStaticScope(...)");
        return kVarI0;
    }

    public final boolean g0() {
        y40.f fVarC0 = c0();
        return (fVarC0 != null ? fVarC0.j() : null) != null;
    }

    @Override // g40.d
    public List<g40.q> getTypeParameters() {
        return this.data.getValue().S();
    }

    @Override // g40.d
    public int hashCode() {
        return y30.a.c(this).hashCode();
    }

    @Override // g40.d
    public boolean r() {
        y40.f fVarC0 = c0();
        return fVarC0 != null && y40.a.b(fVarC0);
    }

    @Override // g40.d
    public boolean s(Object value) {
        Integer numG = v40.f.g(f());
        if (numG != null) {
            return kotlin.jvm.internal.u0.m(value, numG.intValue());
        }
        Class clsK = v40.f.k(f());
        if (clsK == null) {
            clsK = f();
        }
        return clsK.isInstance(value);
    }

    @Override // g40.d
    public String t() {
        return this.data.getValue().Q();
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        t50.b bVarY = Y();
        t50.c cVarF = bVarY.f();
        if (cVarF.c()) {
            str = "";
        } else {
            str = cVarF.a() + com.modiface.mfecommon.utils.h.f20778d;
        }
        sb2.append(str + x60.r.O(bVarY.g().a(), com.modiface.mfecommon.utils.h.f20778d, '$', false, 4, null));
        return sb2.toString();
    }

    @Override // g40.d
    public String u() {
        return this.data.getValue().R();
    }
}
