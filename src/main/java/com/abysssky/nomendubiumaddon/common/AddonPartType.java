package com.abysssky.nomendubiumaddon.common;

import com.abysssky.nomendubiumaddon.registry.AddonItems;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public enum AddonPartType {
    // Mosasaurus (Aquatic Marine Reptile - 3 parts)
    MOSASAURUS_BODY(
        "mosasaurus_body",
        ChimeraPartCategory.BODY,
        SkeletonPartType.SHELLED_BODY,
        "mosasaurus_body",
        "mosasaurus_skeleton",
        () -> AddonItems.MOSASAURUS_BODY_FOSSIL.get(),
        connections(-18.0F, -22.0F, -18.0F, 22.0F, -26.0F, 0.0F),
        bounds(-1.15D, 0.001D, -1.45D, 1.15D, 1.85D, 1.45D)
    ),
    MOSASAURUS_HEAD(
        "mosasaurus_head",
        ChimeraPartCategory.HEAD,
        SkeletonPartType.CRUNCHING_HEAD,
        "mosasaurus_head",
        "mosasaurus_skull",
        () -> AddonItems.MOSASAURUS_HEAD_FOSSIL.get(),
        null,
        bounds(-0.55D, -0.55D, 0.0D, 0.55D, 0.55D, 2.50D)
    ),
    MOSASAURUS_TAIL(
        "mosasaurus_tail",
        ChimeraPartCategory.TAIL,
        SkeletonPartType.SPIKED_TAIL,
        "mosasaurus_tail",
        "mosasaurus_tail_fossil",
        () -> AddonItems.MOSASAURUS_TAIL_FOSSIL.get(),
        null,
        bounds(-0.45D, -0.55D, -3.10D, 0.45D, 0.85D, 0.0D)
    ),

    // Megalodon (Aquatic Apex Shark - 3 parts)
    MEGALODON_BODY(
        "megalodon_body",
        ChimeraPartCategory.BODY,
        SkeletonPartType.HULKING_BODY,
        "megalodon_body",
        "megalodon_skeleton",
        () -> AddonItems.MEGALODON_BODY_FOSSIL.get(),
        connections(-22.0F, -23.0F, -22.0F, 23.0F, -34.0F, 0.0F),
        bounds(-1.40D, 0.001D, -1.55D, 1.40D, 2.35D, 1.55D)
    ),
    MEGALODON_HEAD(
        "megalodon_head",
        ChimeraPartCategory.HEAD,
        SkeletonPartType.CRUNCHING_HEAD,
        "megalodon_head",
        "megalodon_skull",
        () -> AddonItems.MEGALODON_HEAD_FOSSIL.get(),
        null,
        bounds(-0.85D, -0.75D, 0.0D, 0.85D, 0.75D, 2.10D)
    ),
    MEGALODON_TAIL(
        "megalodon_tail",
        ChimeraPartCategory.TAIL,
        SkeletonPartType.SPIKED_TAIL,
        "megalodon_tail",
        "megalodon_tail_fossil",
        () -> AddonItems.MEGALODON_TAIL_FOSSIL.get(),
        null,
        bounds(-0.50D, -0.95D, -2.85D, 0.50D, 1.45D, 0.0D)
    ),

    // Quetzalcoatlus (Avian Giant Pterosaur - 3 parts)
    QUETZALCOATLUS_BODY(
        "quetzalcoatlus_body",
        ChimeraPartCategory.BODY,
        SkeletonPartType.AVIAN_BODY,
        "quetzalcoatlus_body",
        "quetzalcoatlus_skeleton",
        () -> AddonItems.QUETZALCOATLUS_BODY_FOSSIL.get(),
        connections(-38.0F, -14.0F, -34.0F, 15.0F, -44.0F, -2.0F),
        bounds(-1.05D, 0.001D, -1.10D, 1.05D, 2.85D, 1.15D)
    ),
    QUETZALCOATLUS_HEAD(
        "quetzalcoatlus_head",
        ChimeraPartCategory.HEAD,
        SkeletonPartType.BEAKED_HEAD,
        "quetzalcoatlus_head",
        "quetzalcoatlus_skull",
        () -> AddonItems.QUETZALCOATLUS_HEAD_FOSSIL.get(),
        null,
        bounds(-0.45D, -0.25D, 0.0D, 0.45D, 2.65D, 3.10D)
    ),
    QUETZALCOATLUS_TAIL(
        "quetzalcoatlus_tail",
        ChimeraPartCategory.TAIL,
        SkeletonPartType.FAN_TAIL,
        "quetzalcoatlus_tail",
        "quetzalcoatlus_tail_fossil",
        () -> AddonItems.QUETZALCOATLUS_TAIL_FOSSIL.get(),
        null,
        bounds(-0.35D, -0.25D, -1.45D, 0.35D, 0.35D, 0.0D)
    );

    private static final Map<String, AddonPartType> BY_ID = new HashMap<>();

    static {
        for (AddonPartType type : values()) {
            BY_ID.put(type.id, type);
        }
    }

    private final String id;
    private final ChimeraPartCategory category;
    private final SkeletonPartType fallbackSkeletonType;
    private final String livingTexture;
    private final String skeletonTexture;
    private final Supplier<Item> itemSupplier;
    private final Connections connections;
    private final Bounds bounds;

    AddonPartType(
        String id,
        ChimeraPartCategory category,
        SkeletonPartType fallbackSkeletonType,
        String livingTexture,
        String skeletonTexture,
        Supplier<Item> itemSupplier,
        @Nullable Connections connections,
        Bounds bounds
    ) {
        this.id = id;
        this.category = category;
        this.fallbackSkeletonType = fallbackSkeletonType;
        this.livingTexture = livingTexture;
        this.skeletonTexture = skeletonTexture;
        this.itemSupplier = itemSupplier;
        this.connections = connections;
        this.bounds = bounds;
    }

    @Nullable
    public static AddonPartType byId(@Nullable String id) {
        if (id == null || id.isEmpty()) {
            return null;
        }
        return BY_ID.get(id);
    }

    public String id() {
        return this.id;
    }

    public ChimeraPartCategory category() {
        return this.category;
    }

    public boolean isBody() {
        return this.category == ChimeraPartCategory.BODY;
    }

    public SkeletonPartType fallbackSkeletonType() {
        return this.fallbackSkeletonType;
    }

    public String livingTexture() {
        return this.livingTexture;
    }

    public String skeletonTexture() {
        return this.skeletonTexture;
    }

    public Item item() {
        return this.itemSupplier.get();
    }

    public Vec3 attachmentOffset(ChimeraPartCategory attachment, float yaw) {
        if (this.connections == null) {
            return Vec3.ZERO;
        }
        final Connection connection = this.connections.get(attachment);
        if (connection == null) {
            return Vec3.ZERO;
        }
        final double angle = Math.toRadians(yaw);
        final double distance = -connection.z / 16.0D;
        return new Vec3(-Math.sin(angle) * distance, -connection.y / 16.0D, Math.cos(angle) * distance);
    }

    public AABB interactionBox(Vec3 position, float yaw) {
        return this.bounds.at(position, yaw, this.isBody());
    }

    public EntityDimensions entityDimensions() {
        return this.bounds.dimensions(this.isBody());
    }

    private static Connections connections(float headY, float headZ, float tailY, float tailZ, float backY, float backZ) {
        return new Connections(new Connection(headY, headZ), new Connection(tailY, tailZ), new Connection(backY, backZ));
    }

    private static Bounds bounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return new Bounds(minX, minY, minZ, maxX, maxY, maxZ);
    }

    private record Connections(Connection head, Connection tail, Connection back) {
        private Connection get(ChimeraPartCategory category) {
            return switch (category) {
                case HEAD -> head;
                case TAIL -> tail;
                case BACK -> back;
                case BODY -> null;
            };
        }
    }

    private record Connection(float y, float z) {}

    private record Bounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        private static final double PADDING = 1.0D / 16.0D;

        private AABB at(Vec3 position, float yaw, boolean body) {
            double paddedMinX = minX - PADDING;
            double paddedMaxX = maxX + PADDING;
            if (paddedMaxX - paddedMinX < 0.25D) {
                final double centerX = (paddedMinX + paddedMaxX) * 0.5D;
                paddedMinX = centerX - 0.125D;
                paddedMaxX = centerX + 0.125D;
            }
            final double paddedMinZ = minZ - PADDING;
            final double paddedMaxZ = maxZ + PADDING;

            final double radians = Math.toRadians(yaw);
            final double sin = Math.sin(radians);
            final double cos = Math.cos(radians);
            double rotatedMinX = Double.POSITIVE_INFINITY;
            double rotatedMinZ = Double.POSITIVE_INFINITY;
            double rotatedMaxX = Double.NEGATIVE_INFINITY;
            double rotatedMaxZ = Double.NEGATIVE_INFINITY;

            for (final double x : new double[] { paddedMinX, paddedMaxX }) {
                for (final double z : new double[] { paddedMinZ, paddedMaxZ }) {
                    final double rx = x * cos - z * sin;
                    final double rz = x * sin + z * cos;
                    rotatedMinX = Math.min(rotatedMinX, rx);
                    rotatedMinZ = Math.min(rotatedMinZ, rz);
                    rotatedMaxX = Math.max(rotatedMaxX, rx);
                    rotatedMaxZ = Math.max(rotatedMaxZ, rz);
                }
            }

            final double paddedMinY = body ? Math.max(0.0D, minY - PADDING) : minY - PADDING;
            return new AABB(
                position.x + rotatedMinX, position.y + paddedMinY, position.z + rotatedMinZ,
                position.x + rotatedMaxX, position.y + maxY + PADDING, position.z + rotatedMaxZ
            );
        }

        private EntityDimensions dimensions(boolean body) {
            final double width = Math.max(maxX - minX, maxZ - minZ) + PADDING * 2.0D;
            final double bottom = body ? Math.max(0.0D, minY - PADDING) : minY - PADDING;
            final double height = maxY + PADDING - bottom;
            return EntityDimensions.fixed((float) width, (float) height);
        }
    }
}
