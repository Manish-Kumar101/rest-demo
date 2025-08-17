package com.example.rest_demo.service.impl;

import com.example.rest_demo.model.CloudVendor;
import com.example.rest_demo.repository.CloudVendorRepository;
import com.example.rest_demo.service.CloudVendorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CloudVendorServiceimpl implements CloudVendorService
{

    CloudVendorRepository cloudvendorrepository;

    public CloudVendorServiceimpl(CloudVendorRepository cloudvendorrepository)
    {
        this.cloudvendorrepository = cloudvendorrepository;
    }

    @Override
    public String createCloudVendor(CloudVendor cloudvendor) {
        cloudvendorrepository.save(cloudvendor);
        return "Success";
    }

    @Override
    public String updateCloudVendor(CloudVendor cloudvendor) {
        cloudvendorrepository.save(cloudvendor);
        return "Success";
    }

    @Override
    public String deleteCloudVendor(String cloudVendorId) {
        cloudvendorrepository.deleteById(cloudVendorId);
        return "Success";
    }

    @Override
    public CloudVendor getCloudVendor(String cloudVendorId) {
        return cloudvendorrepository.findById(cloudVendorId).get();
    }

    @Override
    public List<CloudVendor> getAllCloudVendors() {
        return cloudvendorrepository.findAll();
    }
}
