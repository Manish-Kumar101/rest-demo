package com.example.rest_demo.controller;

import com.example.rest_demo.model.CloudVendor;
import com.example.rest_demo.service.CloudVendorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cloudvendor")
public class CloudAPIService
{
    CloudVendorService cloudvendorservice;

    public CloudAPIService(CloudVendorService cloudvendorservice) {
        this.cloudvendorservice = cloudvendorservice;
    }

    @GetMapping("{vendorId}")
    public CloudVendor getCloudVendorDetails(@PathVariable("vendorId") String vendorId)
    {
        return cloudvendorservice.getCloudVendor(vendorId);
    }

    @GetMapping()
    public List<CloudVendor> getAllCloudVendorDetails()
    {
        return cloudvendorservice.getAllCloudVendors();
    }

    @PostMapping
    public String createCloudVendorDetails(@RequestBody CloudVendor cloudvendor)
    {
        cloudvendorservice.createCloudVendor(cloudvendor);
        return "Cloud Vendor Created Successfully :";
    }

    @PutMapping
    public String updateCloudVendorDetails(@RequestBody CloudVendor cloudvendor)
    {
        cloudvendorservice.updateCloudVendor(cloudvendor);
        return "Cloud Vendor Updated Successfully :";
    }

    @DeleteMapping("{vendorId}")
    public String deleteCloudVendorDetails(@PathVariable("vendorId") String vendorId)
    {
        cloudvendorservice.deleteCloudVendor(vendorId);
        return "Cloud Vendor Deleted Successfully :";
    }
}
