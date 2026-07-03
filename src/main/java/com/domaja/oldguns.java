package com.domaja;

import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.bukkit.util.Vector;
import org.joml.AxisAngle4f;
import org.joml.Vector3f;

import java.util.Arrays;

public final class oldguns extends JavaPlugin implements Listener {

    private final java.util.Set<Player> reloadingPlayers = new java.util.HashSet<>();
    private final java.util.Set<Player> emptyPlayers = new java.util.HashSet<>();
    private ShapedRecipe gunRecipe;
    private ShapedRecipe casingRecipe;
    private ShapedRecipe goodCasingRecipe;
    private ShapedRecipe tntammo;

    @Override
    public void onEnable() {
        NamespacedKey GUN_RECIPE_KEY = new NamespacedKey(this, "old_gun");
        NamespacedKey CASING_RECIPE_KEY = new NamespacedKey(this, "casing");
        NamespacedKey GOOD_CASING_RECIPE_KEY = new NamespacedKey(this, "goodcasing");
        NamespacedKey SHAMPOL_RECIPE_KEY = new NamespacedKey(this, "shampol");
        NamespacedKey AMMO_RECIPE_KEY = new NamespacedKey(this, "ammo");
        NamespacedKey TNT_AMMO_RECIPE_KEY = new NamespacedKey(this, "tntammo");
        NamespacedKey FAST_GUN_RECIPE_KEY = new NamespacedKey(this, "old_gun_fast");
        NamespacedKey MAGAZINE_RECIPE_KEY = new NamespacedKey(this, "magazine");

        Bukkit.getPluginManager().registerEvents(this, this);
        getServer().getPluginManager().registerEvents(new GunUnlock(this), this);

        createGunRecipe(GUN_RECIPE_KEY);
        createCasingRecipe(CASING_RECIPE_KEY);
        createGoodCasingRecipe(GOOD_CASING_RECIPE_KEY);
        createShampolRecipe(SHAMPOL_RECIPE_KEY);
        createAmmoRecipe(AMMO_RECIPE_KEY);
        createTntAmmoRecipe(TNT_AMMO_RECIPE_KEY);
        createFastPistolRecipe(FAST_GUN_RECIPE_KEY);
        createMagazineRecipe(MAGAZINE_RECIPE_KEY);
        getLogger().info("Плагин oldguns успешно запущен, кастомный предмет добавлен!");

    }

    public void createMagazineRecipe(NamespacedKey key) {
        ItemStack magazine = createMagazineItem();
        ShapedRecipe magazineRecipe = new ShapedRecipe(key, magazine);
        magazineRecipe.shape("I I", "I I", "IBI");
        magazineRecipe.setIngredient('B', Material.IRON_BLOCK);
        magazineRecipe.setIngredient('I', Material.IRON_INGOT);

        Bukkit.addRecipe(magazineRecipe);
    }

    public ItemStack createMagazineItem() {

        ItemStack magazine = new ItemStack(Material.PRISMARINE_CRYSTALS);
        ItemMeta meta = magazine.getItemMeta();
        meta.setDisplayName("Пистолетный Магазин");
        meta.setLore(Arrays.asList("Сделан вручную", "Обычный"));
        NamespacedKey mkey = NamespacedKey.minecraft("magazine");
        meta.setCustomModelData(1242145673);
        meta.setItemModel(mkey);
        magazine.setItemMeta(meta);

        return magazine;
    }

    public void createFastPistolRecipe(NamespacedKey key) {
        ItemStack fastpistol = createFastPistolItem();
        ShapedRecipe fastpistolRecipe = new ShapedRecipe(key, fastpistol);
        fastpistolRecipe.shape("   ", "MIF", "WWW");
        fastpistolRecipe.setIngredient('F', Material.FLINT);
        fastpistolRecipe.setIngredient('I', Material.IRON_INGOT);
        fastpistolRecipe.setIngredient('M', new RecipeChoice.ExactChoice(createMagazineItem()));
        fastpistolRecipe.setIngredient('W', new RecipeChoice.ExactChoice(createGoodCasingItem()));

        Bukkit.addRecipe(fastpistolRecipe);
    }

    public ItemStack createFastPistolItem() {

        ItemStack gun = new ItemStack(Material.IRON_HORSE_ARMOR);
        ItemMeta meta = gun.getItemMeta();
        meta.setDisplayName("Скорострельный Старинный Пистолет");
        meta.setLore(Arrays.asList("Сделан вручную", "Качественный Пистолет"));
        NamespacedKey mkey = NamespacedKey.minecraft("pistol_fast");
        meta.setCustomModelData(1421124);
        meta.setItemModel(mkey);
        gun.setItemMeta(meta);

        return gun;
    }

    public void createTntAmmoRecipe(NamespacedKey key) {
        ItemStack tntammo = createTntAmmoItem();
        ShapedRecipe tntammoRecipe = new ShapedRecipe(key, tntammo);
        tntammoRecipe.shape("III", "ISI", "III");
        tntammoRecipe.setIngredient('I', Material.IRON_NUGGET);
        tntammoRecipe.setIngredient('S', Material.TNT);

        Bukkit.addRecipe(tntammoRecipe);
    }

    public ItemStack createTntAmmoItem() {

        ItemStack tntammo = new ItemStack(Material.PRISMARINE_CRYSTALS);
        ItemMeta meta = tntammo.getItemMeta();
        meta.setDisplayName("Взрывная Пуля");
        meta.setLore(Arrays.asList("Сделана вручную", "Эпическая"));
        NamespacedKey mkey = NamespacedKey.minecraft("tntammo");
        meta.setCustomModelData(525252526);
        meta.setItemModel(mkey);
        tntammo.setItemMeta(meta);

        return tntammo;
    }

    public void createShampolRecipe(NamespacedKey key) {
        ItemStack shampol = createShampolItem();
        ShapedRecipe shampolRecipe = new ShapedRecipe(key, shampol);
        shampolRecipe.shape(" I ", " I ", "FWF");
        shampolRecipe.setIngredient('I', Material.IRON_INGOT);
        shampolRecipe.setIngredient('W', Material.OAK_LOG);
        shampolRecipe.setIngredient('F', Material.FLINT);

        Bukkit.addRecipe(shampolRecipe);
    }

    public void createAmmoRecipe(NamespacedKey key) {
        ItemStack ammo = createAmmoItem();
        ShapedRecipe ammoRecipe = new ShapedRecipe(key, ammo);
        ammoRecipe.shape("III", "ISI", "III");
        ammoRecipe.setIngredient('I', Material.IRON_NUGGET);
        ammoRecipe.setIngredient('S', Material.STONE);

        Bukkit.addRecipe(ammoRecipe);
    }

    public ItemStack createAmmoItem() {

        ItemStack ammo = new ItemStack(Material.PRISMARINE_CRYSTALS);
        ItemMeta meta = ammo.getItemMeta();
        meta.setDisplayName("Пуля");
        meta.setLore(Arrays.asList("Сделана вручную", "Обычная"));
        NamespacedKey mkey = NamespacedKey.minecraft("ammo");
        meta.setCustomModelData(525252525);
        meta.setItemModel(mkey);
        ammo.setItemMeta(meta);

        return ammo;
    }

    public ItemStack createShampolItem() {

        ItemStack shampol = new ItemStack(Material.IRON_HORSE_ARMOR);
        ItemMeta meta = shampol.getItemMeta();
        meta.setDisplayName("Шампол");
        meta.setLore(Arrays.asList("Сделан вручную", "Обычный", "Используется для подачи пули в ствол"));
        NamespacedKey mkey = NamespacedKey.minecraft("shompol");
        meta.setCustomModelData(525252524);
        meta.setItemModel(mkey);
        shampol.setItemMeta(meta);

        return shampol;
    }

    public void createGoodCasingRecipe(NamespacedKey key) {
        ItemStack goodcasing = createGoodCasingItem();
        ShapedRecipe goodCasingRecipe = new ShapedRecipe(key, goodcasing);
        goodCasingRecipe.shape("WWW", "WIW", "WWW");
        goodCasingRecipe.setIngredient('I', new RecipeChoice.ExactChoice(createCasingItem()));
        goodCasingRecipe.setIngredient('W', Material.OAK_LOG);

        Bukkit.addRecipe(goodCasingRecipe);
    }

    public ItemStack createGoodCasingItem() {

        ItemStack goodcasing = new ItemStack(Material.IRON_HORSE_ARMOR);
        ItemMeta meta = goodcasing.getItemMeta();
        meta.setDisplayName("Улучшеный Корпус Пистолета");
        meta.setLore(Arrays.asList("Сделан вручную", "Улучшений"));
        NamespacedKey mkey = NamespacedKey.minecraft("pistolcasinggood");
        meta.setCustomModelData(525252523);
        meta.setItemModel(mkey);
        goodcasing.setItemMeta(meta);

        return goodcasing;
    }

    public void createCasingRecipe(NamespacedKey key) {
        ItemStack casing = createCasingItem();
        ShapedRecipe casingRecipe = new ShapedRecipe(key, casing);
        casingRecipe.shape("WWW", "WIW", "WWW");
        casingRecipe.setIngredient('I', Material.IRON_INGOT);
        casingRecipe.setIngredient('W', Material.OAK_LOG);

        Bukkit.addRecipe(casingRecipe);
    }

    public ItemStack createCasingItem() {

        ItemStack casing = new ItemStack(Material.IRON_HORSE_ARMOR);
        ItemMeta meta = casing.getItemMeta();
        meta.setDisplayName("Обычный Корпус Пистолета");
        meta.setLore(Arrays.asList("Сделан вручную", "Обычный"));
        NamespacedKey mkey = NamespacedKey.minecraft("pistolcasing");
        meta.setCustomModelData(525252522);
        meta.setItemModel(mkey);
        casing.setItemMeta(meta);

        return casing;
    }

    public void createGunRecipe(NamespacedKey key) {
        ItemStack gun = createGunItem();
        ShapedRecipe gunRecipe = new ShapedRecipe(key, gun);
        gunRecipe.shape("   ", " IF", "  W");
        gunRecipe.setIngredient('F', Material.FLINT);
        gunRecipe.setIngredient('I', Material.IRON_INGOT);
        gunRecipe.setIngredient('W', new RecipeChoice.ExactChoice(createGoodCasingItem()));

        Bukkit.addRecipe(gunRecipe);
    }

    public ItemStack createGunItem() {

        ItemStack gun = new ItemStack(Material.IRON_HORSE_ARMOR);
        ItemMeta meta = gun.getItemMeta();
        meta.setDisplayName("Старинный Пистолет");
        meta.setLore(Arrays.asList("Сделан вручную", "Качественный Пистолет"));
        NamespacedKey mkey = NamespacedKey.minecraft("pistol");
        meta.setCustomModelData(52525252);
        meta.setItemModel(mkey);
        gun.setItemMeta(meta);

        return gun;
    }

    @Override
    public void onDisable() {

    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {

        if (event.getHand() != EquipmentSlot.HAND) return;
        if (!event.getAction().toString().contains("RIGHT_CLICK")) return;

        final String[] a12 = {"null"};
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();

        if (item.getType() != Material.IRON_HORSE_ARMOR ||
                !item.hasItemMeta() ||
                !item.getItemMeta().hasCustomModelData() ||
                (item.getItemMeta().getCustomModelData() != 52525252 &&
                        item.getItemMeta().getCustomModelData() != 1421124)) {
            return;
        }

        if (item.getType() == Material.IRON_HORSE_ARMOR && // 22222222222222222222
                !item.hasItemMeta()) {
            return;
        }

        ItemStack gunpowder = new ItemStack(Material.GUNPOWDER);
        if (!player.getInventory().containsAtLeast(gunpowder, 1)) {
            player.sendActionBar("❌ У тебя нет пороха для выстрела!");
            return;
        }

        ItemStack shampol = new ItemStack(createShampolItem());
        if (!player.getInventory().containsAtLeast(shampol, 1)) {
            player.sendActionBar("❌ У тебя нет шампола для выстрела!");
            return;
        }

        ItemStack ammo = new ItemStack(createAmmoItem());
        ItemStack tntammo = new ItemStack(createTntAmmoItem());
        if (!player.getInventory().containsAtLeast(ammo, 1) && !player.getInventory().containsAtLeast(tntammo, 1)) {
            player.sendActionBar("❌ У тебя нет пуль для выстрела!");
            return;
        }

        if (item.getType() == Material.IRON_HORSE_ARMOR &&
                item.hasItemMeta() &&
                item.getItemMeta().hasItemModel() &&
                item.getItemMeta().getCustomModelData() == 52525252) {

            if (emptyPlayers.contains(player)) {
                player.sendActionBar("🔄 Пистолет пустой перезаряди на Q!");
                return;
            }

            player.getInventory().removeItem(new ItemStack(Material.GUNPOWDER, 1));

            if (player.getInventory().containsAtLeast(ammo, 1) && !player.getInventory().containsAtLeast(tntammo, 1)) {

                ItemStack ammo2 = createAmmoItem();
                for (int i = 0; i < player.getInventory().getSize(); i++) {
                    ItemStack item2 = player.getInventory().getItem(i);
                    if (item2 != null && item2.isSimilar(ammo2)) {
                        if (item2.getAmount() > 1) {
                            item2.setAmount(item2.getAmount() - 1);
                        } else {
                            player.getInventory().setItem(i, null);
                        }
                        break;
                    }
                }
            }

            if (player.getInventory().containsAtLeast(tntammo, 1) && !player.getInventory().containsAtLeast(ammo, 1)) {

                ItemStack ammo2 = createTntAmmoItem();
                a12[0] = "1";
                for (int i = 0; i < player.getInventory().getSize(); i++) {
                    ItemStack item2 = player.getInventory().getItem(i);
                    if (item2 != null && item2.isSimilar(ammo2)) {
                        if (item2.getAmount() > 1) {
                            item2.setAmount(item2.getAmount() - 1);
                        } else {
                            player.getInventory().setItem(i, null);
                        }
                        break;
                    }
                }
            }

            if (player.getInventory().containsAtLeast(ammo, 1) && player.getInventory().containsAtLeast(tntammo, 1)) {

                ItemStack ammo2 = createAmmoItem();
                for (int i = 0; i < player.getInventory().getSize(); i++) {
                    ItemStack item2 = player.getInventory().getItem(i);
                    if (item2 != null && item2.isSimilar(ammo2)) {
                        if (item2.getAmount() > 1) {
                            item2.setAmount(item2.getAmount() - 1);
                        } else {
                            player.getInventory().setItem(i, null);
                        }
                        break;
                    }
                }
            }

            player.updateInventory();

            NamespacedKey key = new NamespacedKey(this, "custom_snowball");

            Vector direction = player.getLocation().getDirection().normalize();

            Location spawnLocation = player.getEyeLocation().add(direction.multiply(1.5));
            BlockDisplay blockDisplay = (BlockDisplay) player.getWorld().spawn(spawnLocation, BlockDisplay.class);
            blockDisplay.setBlock(Bukkit.createBlockData(Material.STONE));

            Vector3f scale = new Vector3f(0.15f, 0.15f, 0.15f);
            Vector3f translation = new Vector3f(0, 0, 0);
            AxisAngle4f leftRotation = new AxisAngle4f(0, 0, 1, 0);
            AxisAngle4f rightRotation = new AxisAngle4f(0, 0, 1, 0);

            Transformation transformation = new Transformation(
                    translation,
                    leftRotation,
                    scale,
                    rightRotation
            );
            blockDisplay.setTransformation(transformation);
            blockDisplay.setGlowing(false);
            blockDisplay.setGravity(true);
            blockDisplay.setPersistent(true);

            new BukkitRunnable() {
                int ticks = 0;

                @Override
                public void run() {
                    if (blockDisplay.isDead() || ticks++ > 100) {
                        blockDisplay.remove();
                        cancel();
                        return;
                    }

                    Location current = blockDisplay.getLocation();
                    Vector movement = direction.clone().multiply(1.4);
                    movement.setY(movement.getY() - 0.04);
                    Location nextLocation = current.clone().add(movement);

                    // Проверка на столкновение с блоком
                    if (!nextLocation.getBlock().isPassable()) {
                        blockDisplay.remove();
                        current.getWorld().playSound(current, Sound.BLOCK_STONE_BREAK, 1f, 1f);
                        current.getWorld().spawnParticle(Particle.BLOCK_CRUMBLE, current, 20, 0.1, 0.1, 0.1, 0.05, nextLocation.getBlock().getBlockData());
                        if (a12[0].equals("1")) {
                            current.getWorld().createExplosion(current, 3.0f, false, true, player);
                        }
                        cancel();
                        return;
                    }

                    // Проверка на столкновение с сущностями
                    for (Entity entity : current.getWorld().getNearbyEntities(nextLocation, 0.5, 0.5, 0.5)) {
                        if (entity instanceof LivingEntity living && !entity.equals(player)) {
                            double damage = 9.0;
                            living.damage(damage, player);
                            player.sendActionBar("Попал в " + living.getName() + " и нанёс " + damage + " урона.");
                            current.getWorld().playSound(current, Sound.ENTITY_PLAYER_HURT, 1f, 1f);
                            current.getWorld().spawnParticle(Particle.DAMAGE_INDICATOR, living.getLocation().add(0, 1, 0), 10, 0.2, 0.2, 0.2, 0.1);
                            blockDisplay.remove();
                            if (a12[0].equals("1")) {
                                current.getWorld().createExplosion(current, 3.0f, false, true, player);
                            }
                            cancel();
                            return;
                        }
                    }

                    blockDisplay.teleport(nextLocation);
                }
            }.runTaskTimer(this, 0L, 1L);

            blockDisplay.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.5f);
            player.sendActionBar("💥 Выстрел!");

            emptyPlayers.add(player);
        }

        if (item.getType() == Material.IRON_HORSE_ARMOR && // 22222222222222222222
                item.hasItemMeta() &&
                item.getItemMeta().hasItemModel() &&
                item.getItemMeta().getCustomModelData() == 1421124) {

            player.getInventory().removeItem(new ItemStack(Material.GUNPOWDER, 1));

            if (player.getInventory().containsAtLeast(ammo, 1) && !player.getInventory().containsAtLeast(tntammo, 1)) {

                ItemStack ammo2 = createAmmoItem();
                for (int i = 0; i < player.getInventory().getSize(); i++) {
                    ItemStack item2 = player.getInventory().getItem(i);
                    if (item2 != null && item2.isSimilar(ammo2)) {
                        if (item2.getAmount() > 1) {
                            item2.setAmount(item2.getAmount() - 1);
                        } else {
                            player.getInventory().setItem(i, null);
                        }
                        break;
                    }
                }
            }

            if (player.getInventory().containsAtLeast(tntammo, 1) && !player.getInventory().containsAtLeast(ammo, 1)) {

                ItemStack ammo2 = createTntAmmoItem();
                a12[0] = "1";
                for (int i = 0; i < player.getInventory().getSize(); i++) {
                    ItemStack item2 = player.getInventory().getItem(i);
                    if (item2 != null && item2.isSimilar(ammo2)) {
                        if (item2.getAmount() > 1) {
                            item2.setAmount(item2.getAmount() - 1);
                        } else {
                            player.getInventory().setItem(i, null);
                        }
                        break;
                    }
                }
            }

            if (player.getInventory().containsAtLeast(ammo, 1) && player.getInventory().containsAtLeast(tntammo, 1)) {

                ItemStack ammo2 = createAmmoItem();
                for (int i = 0; i < player.getInventory().getSize(); i++) {
                    ItemStack item2 = player.getInventory().getItem(i);
                    if (item2 != null && item2.isSimilar(ammo2)) {
                        if (item2.getAmount() > 1) {
                            item2.setAmount(item2.getAmount() - 1);
                        } else {
                            player.getInventory().setItem(i, null);
                        }
                        break;
                    }
                }
            }

            player.updateInventory();

            NamespacedKey key = new NamespacedKey(this, "custom_snowball2");

            Vector direction = player.getLocation().getDirection().normalize();

            Location spawnLocation = player.getEyeLocation().add(direction.multiply(1.5));
            BlockDisplay blockDisplay = (BlockDisplay) player.getWorld().spawn(spawnLocation, BlockDisplay.class);
            blockDisplay.setBlock(Bukkit.createBlockData(Material.STONE));

            Vector3f scale = new Vector3f(0.15f, 0.15f, 0.15f);
            Vector3f translation = new Vector3f(0, 0, 0);
            AxisAngle4f leftRotation = new AxisAngle4f(0, 0, 1, 0);
            AxisAngle4f rightRotation = new AxisAngle4f(0, 0, 1, 0);

            Transformation transformation = new Transformation(
                    translation,
                    leftRotation,
                    scale,
                    rightRotation
            );
            blockDisplay.setTransformation(transformation);
            blockDisplay.setGlowing(false);
            blockDisplay.setGravity(true);
            blockDisplay.setPersistent(true);

            new BukkitRunnable() {
                int ticks = 0;

                @Override
                public void run() {
                    if (blockDisplay.isDead() || ticks++ > 100) {
                        blockDisplay.remove();
                        cancel();
                        return;
                    }

                    Location current = blockDisplay.getLocation();
                    Vector movement = direction.clone().multiply(1.4);
                    movement.setY(movement.getY() - 0.04);
                    Location nextLocation = current.clone().add(movement);

                    // Проверка на столкновение с блоком
                    if (!nextLocation.getBlock().isPassable()) {
                        blockDisplay.remove();
                        current.getWorld().playSound(current, Sound.BLOCK_STONE_BREAK, 1f, 1f);
                        current.getWorld().spawnParticle(Particle.BLOCK_CRUMBLE, current, 20, 0.1, 0.1, 0.1, 0.05, nextLocation.getBlock().getBlockData());
                        if (a12[0].equals("1")) {
                            current.getWorld().createExplosion(current, 3.0f, false, true, player);
                        }
                        cancel();
                        return;
                    }

                    // Проверка на столкновение с сущностями
                    for (Entity entity : current.getWorld().getNearbyEntities(nextLocation, 0.5, 0.5, 0.5)) {
                        if (entity instanceof LivingEntity living && !entity.equals(player)) {
                            double damage = 9.0;
                            living.damage(damage, player);
                            player.sendActionBar("Попал в " + living.getName() + " и нанёс " + damage + " урона.");
                            current.getWorld().playSound(current, Sound.ENTITY_PLAYER_HURT, 1f, 1f);
                            current.getWorld().spawnParticle(Particle.DAMAGE_INDICATOR, living.getLocation().add(0, 1, 0), 10, 0.2, 0.2, 0.2, 0.1);
                            blockDisplay.remove();
                            if (a12[0].equals("1")) {
                                current.getWorld().createExplosion(current, 3.0f, false, true, player);
                            }
                            cancel();
                            return;
                        }
                    }

                    blockDisplay.teleport(nextLocation);
                }
            }.runTaskTimer(this, 0L, 1L);

            blockDisplay.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.5f);
            player.sendActionBar("💥 Выстрел!");
        }
    }

    @EventHandler
    public void onHorseArmorEquip(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof Horse horse)) return;

        ItemStack item = event.getPlayer().getInventory().getItem(event.getHand());
        if (item == null || item.getType() != Material.IRON_HORSE_ARMOR) return;

        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        NamespacedKey mkey = NamespacedKey.minecraft("pistolcasing");
        if (meta.getItemModel() != null && meta.getItemModel().equals(mkey)) {
            event.setCancelled(true);
            event.getPlayer().sendActionBar(ChatColor.RED + "Этот предмет нельзя надеть на лошадь!");
        }

        NamespacedKey mkey2 = NamespacedKey.minecraft("pistol");
        if (meta.getItemModel() != null && meta.getItemModel().equals(mkey2)) {
            event.setCancelled(true);
            event.getPlayer().sendActionBar(ChatColor.RED + "Этот предмет нельзя надеть на лошадь!");
        }

        NamespacedKey mkey3 = NamespacedKey.minecraft("pistolcasinggood");
        if (meta.getItemModel() != null && meta.getItemModel().equals(mkey3)) {
            event.setCancelled(true);
            event.getPlayer().sendActionBar(ChatColor.RED + "Этот предмет нельзя надеть на лошадь!");
        }

        NamespacedKey mkey4 = NamespacedKey.minecraft("shompol");
        if (meta.getItemModel() != null && meta.getItemModel().equals(mkey4)) {
            event.setCancelled(true);
            event.getPlayer().sendActionBar(ChatColor.RED + "Этот предмет нельзя надеть на лошадь!");
        }

        NamespacedKey mkey5 = NamespacedKey.minecraft("pistol_fast");
        if (meta.getItemModel() != null && meta.getItemModel().equals(mkey5)) {
            event.setCancelled(true);
            event.getPlayer().sendActionBar(ChatColor.RED + "Этот предмет нельзя надеть на лошадь!");
        }
    }

    @EventHandler
    public void onHorseInventoryClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof Horse)) return;

        ItemStack[] itemsToCheck = new ItemStack[] {
                event.getCursor(),
                event.getCurrentItem()
        };

        NamespacedKey[] blockedKeys = {
                NamespacedKey.minecraft("pistolcasing"),
                NamespacedKey.minecraft("pistol"),
                NamespacedKey.minecraft("pistolcasinggood"),
                NamespacedKey.minecraft("shompol"),
                NamespacedKey.minecraft("pistol_fast")
        };

        for (ItemStack item : itemsToCheck) {
            if (item == null || item.getType() != Material.IRON_HORSE_ARMOR) continue;

            ItemMeta meta = item.getItemMeta();
            if (meta == null || meta.getItemModel() == null) continue;

            for (NamespacedKey key : blockedKeys) {
                if (meta.getItemModel().equals(key)) {
                    event.setCancelled(true);
                    if (event.getWhoClicked() instanceof Player player) {
                        player.sendActionBar(ChatColor.RED + "Этот предмет нельзя надеть на лошадь!");
                    }
                    return;
                }
            }
        }
    }

    @EventHandler
    public void onGunDrop(PlayerDropItemEvent event) {
        Item item = event.getItemDrop();
        ItemStack stack = item.getItemStack();
        Player player = event.getPlayer();

        if (stack.getType() == Material.IRON_HORSE_ARMOR &&
                stack.hasItemMeta() &&
                stack.getItemMeta().hasCustomModelData() &&
                stack.getItemMeta().getCustomModelData() == 52525252) {

            if (!emptyPlayers.contains(player)) {
                return;
            }

            event.setCancelled(true);

            if (reloadingPlayers.contains(player)) {
                player.sendActionBar("🔄 Уже перезаряжается!");
                return;
            }

            reloadingPlayers.add(player);
            player.sendActionBar("🔁 Перезарядка...");

            player.getWorld().playSound(player.getLocation(), Sound.BLOCK_LEVER_CLICK, 1.0f, 1.2f);

            Bukkit.getScheduler().runTaskLater(this, () -> {
                reloadingPlayers.remove(player);
                emptyPlayers.remove(player);
                player.sendActionBar("✅ Пистолет перезаряжен!");
                player.getWorld().playSound(player.getLocation(), Sound.BLOCK_ANVIL_USE, 1.0f, 1.0f);
            }, 60L);
        }
    }
}
