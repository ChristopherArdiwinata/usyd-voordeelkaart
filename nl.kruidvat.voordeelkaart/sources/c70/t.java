package c70;

import com.adyen.threeds2.R;
import e70.DeltaCounter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.o0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TrieNode.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 =*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001jB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0001\u0010\u0014J;\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b \u0010!J5\u0010\"\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#JQ\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b(\u0010)JS\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J]\u00102\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00028\u00002\u0006\u00101\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b2\u00103JA\u00104\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b4\u00105J9\u00107\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b=\u0010>J?\u0010?\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\b?\u0010@J9\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\bA\u0010BJA\u0010C\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\bC\u0010@J?\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010F\u001a\u00020E2\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010HJ[\u0010I\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010LJ#\u0010M\u001a\u00020\u000f2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\bM\u0010NJK\u0010O\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u00106\u001a\u00020\u0004H\u0000¢\u0006\u0004\b6\u0010LJ\u0017\u0010Q\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bQ\u0010\u0011J\u0017\u0010R\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bT\u0010SJ#\u0010U\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u0004H\u0000¢\u0006\u0004\bU\u0010VJ%\u0010X\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\bX\u0010YJ'\u0010Z\u001a\u0004\u0018\u00018\u00012\u0006\u0010W\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\bZ\u0010[JQ\u0010\\\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010'\u001a\u00020\u00042\u0006\u0010F\u001a\u00020E2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b\\\u0010]JM\u0010^\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010W\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b^\u0010_JG\u0010`\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010W\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b`\u0010aJO\u0010b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010W\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010'\u001a\u00020\u00042\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\bb\u0010_JI\u0010h\u001a\u00020\u000f\"\u0004\b\u0002\u0010c\"\u0004\b\u0003\u0010d2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0018\u0010g\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u000f0fH\u0000¢\u0006\u0004\bh\u0010iR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010TR\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010TR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010kR4\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b;\u0010l\u001a\u0004\bm\u0010n¨\u0006o"}, d2 = {"Lc70/t;", "K", "V", "", "", "dataMap", "nodeMap", "", "buffer", "Le70/f;", "ownedBy", "<init>", "(II[Ljava/lang/Object;Le70/f;)V", "(II[Ljava/lang/Object;)V", "positionMask", "", "o", "(I)Z", "keyIndex", "p", "(I)Ljava/lang/Object;", "key", "value", "owner", "w", "(ILjava/lang/Object;Ljava/lang/Object;Le70/f;)Lc70/t;", "Lc70/f;", "mutator", "G", "(ILjava/lang/Object;Lc70/f;)Lc70/t;", "nodeIndex", "newNode", "J", "(IILc70/t;Le70/f;)Lc70/t;", "E", "(IILe70/f;)Lc70/t;", "newKeyHash", "newKey", "newValue", "shift", "b", "(IIILjava/lang/Object;Ljava/lang/Object;ILe70/f;)[Ljava/lang/Object;", "x", "(IIILjava/lang/Object;Ljava/lang/Object;ILe70/f;)Lc70/t;", "keyHash1", "key1", "value1", "keyHash2", "key2", "value2", "q", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILe70/f;)Lc70/t;", m20.a.f49006c, "(IILc70/f;)Lc70/t;", "i", "v", "(ILc70/f;)Lc70/t;", "f", "(Ljava/lang/Object;)I", "d", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "r", "(Ljava/lang/Object;Ljava/lang/Object;Lc70/f;)Lc70/t;", "t", "(Ljava/lang/Object;Lc70/f;)Lc70/t;", "u", "otherNode", "Le70/b;", "intersectionCounter", "s", "(Lc70/t;Le70/b;Le70/f;)Lc70/t;", "A", "(Lc70/t;IILe70/b;Lc70/f;)Lc70/t;", "c", "()I", "h", "(Lc70/t;)Z", "F", "(Lc70/t;IILe70/f;)Lc70/t;", "n", "j", "(I)I", "I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(I)Lc70/t;", "keyHash", "g", "(ILjava/lang/Object;I)Z", "l", "(ILjava/lang/Object;I)Ljava/lang/Object;", "z", "(Lc70/t;ILe70/b;Lc70/f;)Lc70/t;", "y", "(ILjava/lang/Object;Ljava/lang/Object;ILc70/f;)Lc70/t;", "B", "(ILjava/lang/Object;ILc70/f;)Lc70/t;", "C", "K1", "V1", "that", "Lkotlin/Function2;", "equalityComparator", "k", "(Lc70/t;Lz30/p;)Z", "a", "Le70/f;", "[Ljava/lang/Object;", "m", "()[Ljava/lang/Object;", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t f12506f = new t(0, 0, new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int dataMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int nodeMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final e70.f ownedBy;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Object[] buffer;

    /* JADX INFO: renamed from: c70.t$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TrieNode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lc70/t$a;", "", "<init>", "()V", "Lc70/t;", "", "EMPTY", "Lc70/t;", "a", "()Lc70/t;", "kotlinx-collections-immutable"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final t a() {
            return t.f12506f;
        }

        private Companion() {
        }
    }

    public t(int i11, int i12, Object[] buffer, e70.f fVar) {
        kotlin.jvm.internal.s.i(buffer, "buffer");
        this.dataMap = i11;
        this.nodeMap = i12;
        this.ownedBy = fVar;
        this.buffer = buffer;
    }

    private final t<K, V> A(t<K, V> otherNode, int positionMask, int shift, DeltaCounter intersectionCounter, f<K, V> mutator) {
        if (o(positionMask)) {
            t<K, V> tVarH = H(I(positionMask));
            if (otherNode.o(positionMask)) {
                return tVarH.z(otherNode.H(otherNode.I(positionMask)), shift + 5, intersectionCounter, mutator);
            }
            if (!otherNode.n(positionMask)) {
                return tVarH;
            }
            int iJ = otherNode.j(positionMask);
            K kP = otherNode.p(iJ);
            V vK = otherNode.K(iJ);
            int size = mutator.size();
            t<K, V> tVarY = tVarH.y(kP != null ? kP.hashCode() : 0, kP, vK, shift + 5, mutator);
            if (mutator.size() == size) {
                intersectionCounter.c(intersectionCounter.getCount() + 1);
            }
            return tVarY;
        }
        if (!otherNode.o(positionMask)) {
            int iJ2 = j(positionMask);
            K kP2 = p(iJ2);
            V vK2 = K(iJ2);
            int iJ3 = otherNode.j(positionMask);
            K kP3 = otherNode.p(iJ3);
            return q(kP2 != null ? kP2.hashCode() : 0, kP2, vK2, kP3 != null ? kP3.hashCode() : 0, kP3, otherNode.K(iJ3), shift + 5, mutator.getOwnership());
        }
        t<K, V> tVarH2 = otherNode.H(otherNode.I(positionMask));
        if (!n(positionMask)) {
            return tVarH2;
        }
        int iJ4 = j(positionMask);
        K kP4 = p(iJ4);
        int i11 = shift + 5;
        if (!tVarH2.g(kP4 != null ? kP4.hashCode() : 0, kP4, i11)) {
            return tVarH2.y(kP4 != null ? kP4.hashCode() : 0, kP4, K(iJ4), i11, mutator);
        }
        intersectionCounter.c(intersectionCounter.getCount() + 1);
        return tVarH2;
    }

    private final t<K, V> D(int keyIndex, int positionMask, f<K, V> mutator) {
        mutator.p(mutator.size() - 1);
        mutator.o(K(keyIndex));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new t<>(positionMask ^ this.dataMap, this.nodeMap, x.h(this.buffer, keyIndex), mutator.getOwnership());
        }
        this.buffer = x.h(this.buffer, keyIndex);
        this.dataMap ^= positionMask;
        return this;
    }

    private final t<K, V> E(int nodeIndex, int positionMask, e70.f owner) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1) {
            return null;
        }
        if (this.ownedBy != owner) {
            return new t<>(this.dataMap, positionMask ^ this.nodeMap, x.i(objArr, nodeIndex), owner);
        }
        this.buffer = x.i(objArr, nodeIndex);
        this.nodeMap ^= positionMask;
        return this;
    }

    private final t<K, V> F(t<K, V> newNode, int nodeIndex, int positionMask, e70.f owner) {
        return newNode == null ? E(nodeIndex, positionMask, owner) : J(nodeIndex, positionMask, newNode, owner);
    }

    private final t<K, V> G(int keyIndex, V value, f<K, V> mutator) {
        if (this.ownedBy == mutator.getOwnership()) {
            this.buffer[keyIndex + 1] = value;
            return this;
        }
        mutator.m(mutator.getModCount() + 1);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[keyIndex + 1] = value;
        return new t<>(this.dataMap, this.nodeMap, objArrCopyOf, mutator.getOwnership());
    }

    private final t<K, V> J(int nodeIndex, int positionMask, t<K, V> newNode, e70.f owner) {
        Object[] objArr = newNode.buffer;
        if (objArr.length == 2 && newNode.nodeMap == 0) {
            if (this.buffer.length == 1) {
                newNode.dataMap = this.nodeMap;
                return newNode;
            }
            return new t<>(this.dataMap ^ positionMask, positionMask ^ this.nodeMap, x.k(this.buffer, nodeIndex, j(positionMask), objArr[0], objArr[1]), owner);
        }
        if (owner != null && this.ownedBy == owner) {
            this.buffer[nodeIndex] = newNode;
            return this;
        }
        Object[] objArr2 = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[nodeIndex] = newNode;
        return new t<>(this.dataMap, this.nodeMap, objArrCopyOf, owner);
    }

    private final V K(int keyIndex) {
        return (V) this.buffer[keyIndex + 1];
    }

    private final Object[] b(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift, e70.f owner) {
        K kP = p(keyIndex);
        return x.j(this.buffer, keyIndex, I(positionMask) + 1, q(kP != null ? kP.hashCode() : 0, kP, K(keyIndex), newKeyHash, newKey, newValue, shift + 5, owner));
    }

    private final int c() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int iBitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i11 = iBitCount * 2; i11 < length; i11++) {
            iBitCount += H(i11).c();
        }
        return iBitCount;
    }

    private final boolean d(K key) {
        return f(key) != -1;
    }

    private final V e(K key) {
        int iF = f(key);
        if (iF != -1) {
            return K(iF);
        }
        return null;
    }

    private final int f(Object key) {
        f40.e eVarV = f40.k.v(f40.k.w(0, this.buffer.length), 2);
        int first = eVarV.getFirst();
        int last = eVarV.getLast();
        int step = eVarV.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return -1;
        }
        while (!kotlin.jvm.internal.s.e(key, p(first))) {
            if (first == last) {
                return -1;
            }
            first += step;
        }
        return first;
    }

    private final boolean h(t<K, V> otherNode) {
        if (this == otherNode) {
            return true;
        }
        if (this.nodeMap != otherNode.nodeMap || this.dataMap != otherNode.dataMap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (this.buffer[i11] != otherNode.buffer[i11]) {
                return false;
            }
        }
        return true;
    }

    private final boolean o(int positionMask) {
        return (positionMask & this.nodeMap) != 0;
    }

    private final K p(int keyIndex) {
        return (K) this.buffer[keyIndex];
    }

    private final t<K, V> q(int keyHash1, K key1, V value1, int keyHash2, K key2, V value2, int shift, e70.f owner) {
        if (shift > 30) {
            return new t<>(0, 0, new Object[]{key1, value1, key2, value2}, owner);
        }
        int iF = x.f(keyHash1, shift);
        int iF2 = x.f(keyHash2, shift);
        if (iF != iF2) {
            return new t<>((1 << iF) | (1 << iF2), 0, iF < iF2 ? new Object[]{key1, value1, key2, value2} : new Object[]{key2, value2, key1, value1}, owner);
        }
        return new t<>(0, 1 << iF, new Object[]{q(keyHash1, key1, value1, keyHash2, key2, value2, shift + 5, owner)}, owner);
    }

    private final t<K, V> r(K key, V value, f<K, V> mutator) {
        int iF = f(key);
        if (iF == -1) {
            mutator.p(mutator.size() + 1);
            return new t<>(0, 0, x.g(this.buffer, 0, key, value), mutator.getOwnership());
        }
        mutator.o(K(iF));
        if (this.ownedBy == mutator.getOwnership()) {
            this.buffer[iF + 1] = value;
            return this;
        }
        mutator.m(mutator.getModCount() + 1);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[iF + 1] = value;
        return new t<>(0, 0, objArrCopyOf, mutator.getOwnership());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final t<K, V> s(t<K, V> otherNode, DeltaCounter intersectionCounter, e70.f owner) {
        e70.a.a(this.nodeMap == 0);
        e70.a.a(this.dataMap == 0);
        e70.a.a(otherNode.nodeMap == 0);
        e70.a.a(otherNode.dataMap == 0);
        Object[] objArr = this.buffer;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + otherNode.buffer.length);
        kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
        int length = this.buffer.length;
        f40.e eVarV = f40.k.v(f40.k.w(0, otherNode.buffer.length), 2);
        int first = eVarV.getFirst();
        int last = eVarV.getLast();
        int step = eVarV.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (d(otherNode.buffer[first])) {
                    intersectionCounter.c(intersectionCounter.getCount() + 1);
                } else {
                    Object[] objArr2 = otherNode.buffer;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.buffer.length) {
            return this;
        }
        if (length == otherNode.buffer.length) {
            return otherNode;
        }
        if (length == objArrCopyOf.length) {
            return new t<>(0, 0, objArrCopyOf, owner);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        kotlin.jvm.internal.s.h(objArrCopyOf2, "copyOf(...)");
        return new t<>(0, 0, objArrCopyOf2, owner);
    }

    private final t<K, V> t(K key, f<K, V> mutator) {
        int iF = f(key);
        return iF != -1 ? v(iF, mutator) : this;
    }

    private final t<K, V> u(K key, V value, f<K, V> mutator) {
        int iF = f(key);
        return (iF == -1 || !kotlin.jvm.internal.s.e(value, K(iF))) ? this : v(iF, mutator);
    }

    private final t<K, V> v(int i11, f<K, V> mutator) {
        mutator.p(mutator.size() - 1);
        mutator.o(K(i11));
        if (this.buffer.length == 2) {
            return null;
        }
        if (this.ownedBy != mutator.getOwnership()) {
            return new t<>(0, 0, x.h(this.buffer, i11), mutator.getOwnership());
        }
        this.buffer = x.h(this.buffer, i11);
        return this;
    }

    private final t<K, V> w(int positionMask, K key, V value, e70.f owner) {
        int iJ = j(positionMask);
        if (this.ownedBy != owner) {
            return new t<>(positionMask | this.dataMap, this.nodeMap, x.g(this.buffer, iJ, key, value), owner);
        }
        this.buffer = x.g(this.buffer, iJ, key, value);
        this.dataMap = positionMask | this.dataMap;
        return this;
    }

    private final t<K, V> x(int keyIndex, int positionMask, int newKeyHash, K newKey, V newValue, int shift, e70.f owner) {
        if (this.ownedBy != owner) {
            return new t<>(this.dataMap ^ positionMask, positionMask | this.nodeMap, b(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner), owner);
        }
        this.buffer = b(keyIndex, positionMask, newKeyHash, newKey, newValue, shift, owner);
        this.dataMap ^= positionMask;
        this.nodeMap |= positionMask;
        return this;
    }

    public final t<K, V> B(int keyHash, K key, int shift, f<K, V> mutator) {
        kotlin.jvm.internal.s.i(mutator, "mutator");
        int iF = 1 << x.f(keyHash, shift);
        if (n(iF)) {
            int iJ = j(iF);
            if (kotlin.jvm.internal.s.e(key, p(iJ))) {
                return D(iJ, iF, mutator);
            }
        } else if (o(iF)) {
            int I = I(iF);
            t<K, V> tVarH = H(I);
            return F(shift == 30 ? tVarH.t(key, mutator) : tVarH.B(keyHash, key, shift + 5, mutator), I, iF, mutator.getOwnership());
        }
        return this;
    }

    public final t<K, V> C(int keyHash, K key, V value, int shift, f<K, V> mutator) {
        f<K, V> fVar;
        t<K, V> tVarC;
        kotlin.jvm.internal.s.i(mutator, "mutator");
        int iF = 1 << x.f(keyHash, shift);
        if (n(iF)) {
            int iJ = j(iF);
            if (kotlin.jvm.internal.s.e(key, p(iJ)) && kotlin.jvm.internal.s.e(value, K(iJ))) {
                return D(iJ, iF, mutator);
            }
        } else if (o(iF)) {
            int I = I(iF);
            t<K, V> tVarH = H(I);
            if (shift == 30) {
                tVarC = tVarH.u(key, value, mutator);
                fVar = mutator;
            } else {
                fVar = mutator;
                tVarC = tVarH.C(keyHash, key, value, shift + 5, fVar);
            }
            return F(tVarC, I, iF, fVar.getOwnership());
        }
        return this;
    }

    public final t<K, V> H(int nodeIndex) {
        Object obj = this.buffer[nodeIndex];
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (t) obj;
    }

    public final int I(int positionMask) {
        return (this.buffer.length - 1) - Integer.bitCount((positionMask - 1) & this.nodeMap);
    }

    public final boolean g(int keyHash, K key, int shift) {
        int iF = 1 << x.f(keyHash, shift);
        if (n(iF)) {
            return kotlin.jvm.internal.s.e(key, p(j(iF)));
        }
        if (!o(iF)) {
            return false;
        }
        t<K, V> tVarH = H(I(iF));
        return shift == 30 ? tVarH.d(key) : tVarH.g(keyHash, key, shift + 5);
    }

    public final int i() {
        return Integer.bitCount(this.dataMap);
    }

    public final int j(int positionMask) {
        return Integer.bitCount((positionMask - 1) & this.dataMap) * 2;
    }

    public final <K1, V1> boolean k(t<K1, V1> that, z30.p<? super V, ? super V1, Boolean> equalityComparator) {
        int i11;
        kotlin.jvm.internal.s.i(that, "that");
        kotlin.jvm.internal.s.i(equalityComparator, "equalityComparator");
        if (this == that) {
            return true;
        }
        int i12 = this.dataMap;
        if (i12 != that.dataMap || (i11 = this.nodeMap) != that.nodeMap) {
            return false;
        }
        if (i12 == 0 && i11 == 0) {
            Object[] objArr = this.buffer;
            if (objArr.length != that.buffer.length) {
                return false;
            }
            Iterable iterableV = f40.k.v(f40.k.w(0, objArr.length), 2);
            if ((iterableV instanceof Collection) && ((Collection) iterableV).isEmpty()) {
                return true;
            }
            Iterator it = iterableV.iterator();
            while (it.hasNext()) {
                int iNextInt = ((o0) it).nextInt();
                K1 k1P = that.p(iNextInt);
                V1 v1K = that.K(iNextInt);
                int iF = f(k1P);
                if (!(iF != -1 ? equalityComparator.invoke(K(iF), v1K).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        int iBitCount = Integer.bitCount(i12) * 2;
        f40.e eVarV = f40.k.v(f40.k.w(0, iBitCount), 2);
        int first = eVarV.getFirst();
        int last = eVarV.getLast();
        int step = eVarV.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (kotlin.jvm.internal.s.e(p(first), that.p(first)) && equalityComparator.invoke(K(first), that.K(first)).booleanValue()) {
                if (first != last) {
                    first += step;
                }
            }
            return false;
        }
        int length = this.buffer.length;
        while (iBitCount < length) {
            if (!H(iBitCount).k(that.H(iBitCount), equalityComparator)) {
                return false;
            }
            iBitCount++;
        }
        return true;
    }

    public final V l(int keyHash, K key, int shift) {
        int iF = 1 << x.f(keyHash, shift);
        if (n(iF)) {
            int iJ = j(iF);
            if (kotlin.jvm.internal.s.e(key, p(iJ))) {
                return K(iJ);
            }
            return null;
        }
        if (!o(iF)) {
            return null;
        }
        t<K, V> tVarH = H(I(iF));
        return shift == 30 ? tVarH.e(key) : tVarH.l(keyHash, key, shift + 5);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Object[] getBuffer() {
        return this.buffer;
    }

    public final boolean n(int positionMask) {
        return (positionMask & this.dataMap) != 0;
    }

    public final t<K, V> y(int keyHash, K key, V value, int shift, f<K, V> mutator) {
        f<K, V> fVar;
        t<K, V> tVarY;
        kotlin.jvm.internal.s.i(mutator, "mutator");
        int iF = 1 << x.f(keyHash, shift);
        if (n(iF)) {
            int iJ = j(iF);
            if (kotlin.jvm.internal.s.e(key, p(iJ))) {
                mutator.o(K(iJ));
                return K(iJ) == value ? this : G(iJ, value, mutator);
            }
            mutator.p(mutator.size() + 1);
            return x(iJ, iF, keyHash, key, value, shift, mutator.getOwnership());
        }
        if (!o(iF)) {
            mutator.p(mutator.size() + 1);
            return w(iF, key, value, mutator.getOwnership());
        }
        int I = I(iF);
        t<K, V> tVarH = H(I);
        if (shift == 30) {
            tVarY = tVarH.r(key, value, mutator);
            fVar = mutator;
        } else {
            fVar = mutator;
            tVarY = tVarH.y(keyHash, key, value, shift + 5, fVar);
        }
        return tVarH == tVarY ? this : J(I, iF, tVarY, fVar.getOwnership());
    }

    public final t<K, V> z(t<K, V> otherNode, int shift, DeltaCounter intersectionCounter, f<K, V> mutator) {
        kotlin.jvm.internal.s.i(otherNode, "otherNode");
        kotlin.jvm.internal.s.i(intersectionCounter, "intersectionCounter");
        f<K, V> mutator2 = mutator;
        kotlin.jvm.internal.s.i(mutator2, "mutator");
        if (this == otherNode) {
            intersectionCounter.b(c());
            return this;
        }
        int i11 = shift;
        if (i11 > 30) {
            return s(otherNode, intersectionCounter, mutator2.getOwnership());
        }
        int i12 = this.nodeMap | otherNode.nodeMap;
        int i13 = this.dataMap;
        int i14 = otherNode.dataMap;
        int i15 = (i13 ^ i14) & (~i12);
        int i16 = i13 & i14;
        while (i16 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i16);
            if (kotlin.jvm.internal.s.e(p(j(iLowestOneBit)), otherNode.p(otherNode.j(iLowestOneBit)))) {
                i15 |= iLowestOneBit;
            } else {
                i12 |= iLowestOneBit;
            }
            i16 ^= iLowestOneBit;
        }
        if ((i12 & i15) != 0) {
            throw new IllegalStateException("Check failed.");
        }
        t<K, V> tVar = (kotlin.jvm.internal.s.e(this.ownedBy, mutator2.getOwnership()) && this.dataMap == i15 && this.nodeMap == i12) ? this : new t<>(i15, i12, new Object[(Integer.bitCount(i15) * 2) + Integer.bitCount(i12)]);
        int i17 = 0;
        int i18 = i12;
        int i19 = 0;
        while (i18 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i18);
            tVar.buffer[(r11.length - 1) - i19] = A(otherNode, iLowestOneBit2, i11, intersectionCounter, mutator2);
            i19++;
            i18 ^= iLowestOneBit2;
            i11 = shift;
            mutator2 = mutator;
        }
        while (i15 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i15);
            int i21 = i17 * 2;
            if (otherNode.n(iLowestOneBit3)) {
                int iJ = otherNode.j(iLowestOneBit3);
                tVar.buffer[i21] = otherNode.p(iJ);
                tVar.buffer[i21 + 1] = otherNode.K(iJ);
                if (n(iLowestOneBit3)) {
                    intersectionCounter.c(intersectionCounter.getCount() + 1);
                }
            } else {
                int iJ2 = j(iLowestOneBit3);
                tVar.buffer[i21] = p(iJ2);
                tVar.buffer[i21 + 1] = K(iJ2);
            }
            i17++;
            i15 ^= iLowestOneBit3;
        }
        return h(tVar) ? this : otherNode.h(tVar) ? otherNode : tVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(int i11, int i12, Object[] buffer) {
        this(i11, i12, buffer, null);
        kotlin.jvm.internal.s.i(buffer, "buffer");
    }
}
