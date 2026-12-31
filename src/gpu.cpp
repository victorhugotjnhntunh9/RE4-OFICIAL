#include <vulkan/vulkan.h>
#include <iostream>
#include <vector>

int main() {
    VkInstance instance;

    VkApplicationInfo app{};
    app.sType = VK_STRUCTURE_TYPE_APPLICATION_INFO;
    app.pApplicationName = "UltraPort Android";
    app.apiVersion = VK_API_VERSION_1_1;

    VkInstanceCreateInfo create{};
    create.sType = VK_STRUCTURE_TYPE_INSTANCE_CREATE_INFO;
    create.pApplicationInfo = &app;

    if (vkCreateInstance(&create, nullptr, &instance) != VK_SUCCESS) {
        std::cout << "Erro ao iniciar Vulkan!\n";
        return 1;
    }

    uint32_t count = 0;
    vkEnumeratePhysicalDevices(instance, &count, nullptr);

    std::vector<VkPhysicalDevice> devices(count);
    vkEnumeratePhysicalDevices(instance, &count, devices.data());

    for (auto device : devices) {
        VkPhysicalDeviceProperties props{};
        vkGetPhysicalDeviceProperties(device, &props);

        std::cout << "ULTRAPORT ANDROID\n";
        std::cout << "GPU: " << props.deviceName << "\n";
        std::cout << "Vulkan: "
                  << VK_VERSION_MAJOR(props.apiVersion) << "."
                  << VK_VERSION_MINOR(props.apiVersion) << "\n";
    }

    vkDestroyInstance(instance, nullptr);
    return 0;
}
